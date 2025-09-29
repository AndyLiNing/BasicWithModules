
package dev.ning.network.socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class SimpleSocketClient {

    public static void main(String[] args) {
        int port = 1234;

        try(Socket socket = new Socket("localhost", port);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))
        ) {
            System.out.println("Enter a message: ");
            var scanner = new Scanner(System.in);
            var msg = scanner.nextLine();
            // Send message to socker server
            out.println(msg);
            // Read server response
            String response = in.readLine();
            System.out.println("Client received: " + response);
        }
        catch (UnknownHostException e) {
            System.out.println("Server not found: " + e.getMessage());
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
