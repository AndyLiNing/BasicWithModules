package dev.ning.network.socket.SimpleSocket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SimpleSocketServer {

    public static void main(String[] args) {
        final int port = 1234;

        try ( ExecutorService executor = Executors.newFixedThreadPool(10);
              ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Before Server Socket Accept");
            while (true) {
                Socket socket = serverSocket.accept();
                // Spawn a worker thread for this client
                // new Thread(() -> apply(socket)).start();
                executor.submit(() -> apply(socket));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private static void apply(Socket socket) {
        try(socket;
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
                String message;
                while ((message = in.readLine()) != null){
                    System.out.println("Server received Message: " + message);
                    // Send message to socker client
                    out.println(message);
                }
            }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private static void apply2(Socket socket) {
        try (
                socket;
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            String message;
            while ((message = in.readLine()) != null) {
                System.out.println("Server received Message: " + message);
                out.println("Server received : " + message);
            }
        } catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
}

