package ru.otus.java.basic.hw;

import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(6000);
        Socket socket = server.accept();

        BufferedReader in =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out =
                new PrintWriter(socket.getOutputStream(), true);

        out.println("Available operations: + - * /");

        while (true) {
            String request = in.readLine();
            if (request == null) break;

            String[] parts = request.split(" ");
            double a = Double.parseDouble(parts[0]);
            double b = Double.parseDouble(parts[1]);
            String operation = parts[2];

            double result = 0;

            switch (operation) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                case "/": result = a / b; break;
            }

            out.println("Result: " + result);
        }

        socket.close();
        server.close();
    }
}