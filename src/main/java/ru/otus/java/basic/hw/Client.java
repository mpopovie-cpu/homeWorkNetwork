package ru.otus.java.basic.hw;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 6000);

        BufferedReader in =
                new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out =
                new PrintWriter(socket.getOutputStream(), true);

        Scanner scanner = new Scanner(System.in);

        System.out.println(in.readLine());

        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();

        String operation;

        while (true) {
            System.out.print("Enter operation (+ - * /): ");
            operation = scanner.next();

            if (operation.equals("+") ||
                    operation.equals("-") ||
                    operation.equals("*") ||
                    operation.equals("/")) {
                break;
            }

            System.out.println("Invalid operation. Try again.");
        }

        out.println(a + " " + b + " " + operation);

        System.out.println(in.readLine());

        socket.close();
    }
}