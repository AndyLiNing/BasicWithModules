
package dev.ning.network.socket.SimpleSocket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;

public class SimpleSocketClient {

    public static void main(String[] args) {
        int port = 1234;
        try(Socket socket = new Socket("localhost", port);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            Scanner scanner = new Scanner(System.in)
        ) {
            int counter = 1;
            while (true) {

                System.out.println("Enter a message " + counter + ": ");
                var msg = scanner.nextLine();
                counter++;
                if (msg.equalsIgnoreCase("quit")) {
                   break;
                }
                // Send message to socket server
                out.println(msg);
                // Read server response
                String response = in.readLine();
                System.out.println("Client received: " + response);
            }
        }
        catch (UnknownHostException e) {
            System.out.println("Server not found: " + e.getMessage());
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
