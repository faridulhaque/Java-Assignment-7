
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ChatServer {

    private static final int PORT = 5000;

    private static final AtomicInteger userIdCounter = new AtomicInteger(100);

    private static final ConcurrentHashMap<Integer, ClientHandler> clients =
            new ConcurrentHashMap<>();

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Chat Server Started...");
            System.out.println("Waiting for clients...");

            while (true) {

                Socket clientSocket = serverSocket.accept();

                int userId = userIdCounter.incrementAndGet();

                ClientHandler clientHandler =
                        new ClientHandler(clientSocket, userId);

                clients.put(userId, clientHandler);

                Thread thread = new Thread(clientHandler);
                thread.start();

                System.out.println("User " + userId + " connected.");

                broadcast("User " + userId + " joined the chat.", userId);
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static void broadcast(String message, int senderId) {

        for (ClientHandler client : clients.values()) {
            client.sendMessage(message);
        }
    }

    private static class ClientHandler implements Runnable {

        private final Socket socket;
        private final int userId;
        private PrintWriter output;

        public ClientHandler(Socket socket, int userId) {
            this.socket = socket;
            this.userId = userId;
        }

        @Override
        public void run() {

            try {

                BufferedReader input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );

                output = new PrintWriter(
                        socket.getOutputStream(), true
                );

                sendMessage("Welcome! Your User ID is " + userId);

                String message;

                while ((message = input.readLine()) != null) {

                    String formattedMessage =
                            "User " + userId + ": " + message;

                    System.out.println(formattedMessage);

                    broadcast(formattedMessage, userId);
                }

            } catch (IOException e) {

                System.out.println("User " + userId + " disconnected.");

            } finally {

                clients.remove(userId);

                try {
                    socket.close();
                } catch (IOException e) {
                    System.out.println("Error closing client connection.");
                }

                broadcast("User " + userId + " left the chat.", userId);
            }
        }

        public synchronized void sendMessage(String message) {

            if (output != null) {
                output.println(message);
            }
        }
    }
}
