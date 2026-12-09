import java.io.*;
import java.net.*;

public class EchoClient {
    private static final String DEFAULT_HOST = "localhost";
    private static final int DEFAULT_PORT = 8080;

    public static void main(String[] args) {
        // 1. args[0] overrides host; args[1] overrides port.
        String host = args.length > 0 ? args[0] : DEFAULT_HOST;
        int port = args.length > 1 ? Integer.parseInt(args[1]) : DEFAULT_PORT;

        // Do not put System.in in this resource list; closing it is unnecessary.
        try (Socket socket = new Socket(host, port);
             BufferedReader serverIn = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             PrintWriter serverOut = new PrintWriter(
                     socket.getOutputStream(), true)) {

            BufferedReader console = new BufferedReader(
                    new InputStreamReader(System.in));
            System.out.println("Connected to server at " + host + ":" + port);

            while (true) {
                System.out.print("Enter text: ");
                String message = console.readLine();

                // 2. End cleanly if terminal input itself is closed.
                if (message == null) {
                    break;
                }

                // 3. Send exactly one line.
                serverOut.println(message);

                // 4. For exit, close without waiting for a server response.
                if (message.equalsIgnoreCase("exit")) {
                    break;
                }

                // 5. Read and display exactly one response line.
                String response = serverIn.readLine();
                if (response == null) {
                    System.out.println("Server closed the connection.");
                    break;
                }
                System.out.println(response);
            }
        } catch (UnknownHostException e) {
            System.err.println("Unknown host: " + host);
        } catch (IOException e) {
            System.err.println("Connection error: " + e.getMessage());
        }
    }
}