import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server!");
            BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

            BufferedReader keyboard = new BufferedReader(
                    new InputStreamReader(System.in));

            String msg;

            while (true) {
                // Send to server
                System.out.print("You: ");
                msg = keyboard.readLine();
                output.println(msg);
                // Receive from server
                String reply = input.readLine();
                System.out.println("Server: " + reply);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}