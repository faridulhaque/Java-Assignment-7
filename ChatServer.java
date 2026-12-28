import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ChatServer {
    private static final int PORT = 5000;

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Server Started...");
            System.out.println("Waiting for clients...");

            Socket clientSocket = serverSocket.accept();
            System.out.println("client connected" + clientSocket.getInetAddress());

            BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));

            String message;
            while ((message = input.readLine()) != null) {
                System.out.println("Client: " + message);
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}