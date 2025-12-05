package com.lesson;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        messageClient();

        // 192.168.100.14
    }
    public static void messageClient() throws IOException {
        Socket socket = new Socket("localhost", 8080);

        DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
        Scanner scanner = new Scanner(System.in);

        System.out.println("istedyiniz msj yaza bilersiz: ");
        String msg = scanner.nextLine();

        dos.writeUTF(msg);
        dos.flush();

        socket.close();
    }



    public static void photoAsByte() throws IOException {
        Socket socket = new Socket("192.168.100.14", 8080);
        OutputStream outputStream = socket.getOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
        // FileUtility cixmit
    }
}