package com.gpcoder.tcp;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

public class EchoClient {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 9999)) {
            OutputStream os = socket.getOutputStream();
            InputStream is = socket.getInputStream();

            Scanner scanner = new Scanner(System.in);
            while (true) {
                System.out.print("Input: ");
                String line = scanner.nextLine();
                if ("exit".equalsIgnoreCase(line)) break;

                os.write(line.getBytes());
                for (int i = 0; i < line.length(); i++) {
                    System.out.print((char) is.read());
                }
                System.out.println();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
