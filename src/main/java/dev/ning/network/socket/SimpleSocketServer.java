package dev.ning.network.socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleSocketServer {

    public static void main(String[] args) {
        int port = 1234;
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Before Server Socker Accept");
            try(Socket socket = serverSocket.accept();
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true);) {
                String message = in.readLine();
                System.out.println("Server received Message: " + message);

                // Send message to socker client
                out.println("Server received : " + message);

                // Send message to socker client
                out.println("Server received : " + message);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

