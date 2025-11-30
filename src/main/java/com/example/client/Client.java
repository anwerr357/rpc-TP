package client;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 5000);

        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Commande RPC : ");
            String cmd = sc.nextLine();

            if (cmd.equals("quit")) break;

            out.println(cmd);
            System.out.println("Réponse : " + in.readLine());
        }

        socket.close();
    }
}
