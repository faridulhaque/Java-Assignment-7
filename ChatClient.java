
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int PORT = 5000;

    public static void main(String[] args) {

        try (Socket socket = new Socket(SERVER_ADDRESS, PORT)) {

            System.out.println("Connected to Chat Server!");
            System.out.println("Server: " + socket.getInetAddress());

            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true
            );

            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            Thread receiver = new Thread(() -> {

                try {

                    String response;

                    while ((response = input.readLine()) != null) {
                        System.out.println("\n" + response);
                        System.out.print("You: ");
                    }

                } catch (IOException e) {
                    System.out.println("\nConnection closed.");
                }
            });

            receiver.start();

            Scanner scanner = new Scanner(System.in);

            System.out.println("Type your messages.");
            System.out.println("Type 'exit' to leave the chat.");

            // Send messages continuously
            while (true) {

                System.out.print("You: ");

                String message = scanner.nextLine();

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

                output.println(message);
            }

            System.out.println("Leaving chat...");

        } catch (IOException e) {

            System.out.println("Connection error: " + e.getMessage());
        }
    }
}
