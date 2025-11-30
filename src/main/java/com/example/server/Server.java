import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

import impl.GestionNotes;

public class Server {

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Serveur RPC démarré...");

        calcul_service_impl calc = new calcul_service_impl();
        GestionNotes notes = new GestionNotes();
        GestionNotes f  = new GestionNotes();
        while (true) {
            Socket socket = serverSocket.accept();
            System.out.println("Client connecté.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String request = in.readLine();
            String[] parts = request.split(" ");

            String commande = parts[0];

            switch (commande) {

                case "ADD":
                    double a = Double.parseDouble(parts[1]);
                    double b = Double.parseDouble(parts[2]);
                    out.println(calc.addition(a, b));
                    break;

                case "MUL":
                    out.println(calc.multiplication(
                            Double.parseDouble(parts[1]),
                            Double.parseDouble(parts[2])
                    ));
                    break;

                case "SUB":
                    out.println(calc.soustraction(
                            Double.parseDouble(parts[1]),
                            Double.parseDouble(parts[2])
                    ));
                    break;

                case "DIV":
                    out.println(calc.division(
                            Double.parseDouble(parts[1]),
                            Double.parseDouble(parts[2])
                    ));
                    break;

                case "NOTE_ADD":
                    notes.ajouter(Double.parseDouble(parts[1]));
                    out.println("OK");
                    break;

                case "NOTE_DEL":
                    out.println(notes.supprimer(Integer.parseInt(parts[1])) ? "OK" : "ERR");
                    break;

                case "NOTE_MOD":
                    out.println(notes.modifier(
                            Integer.parseInt(parts[1]),
                            Double.parseDouble(parts[2])
                    ) ? "OK" : "ERR");
                    break;

                case "NOTE_LIST":
                    out.println(notes.lister());
                    break;

                default:
                    out.println("Commande inconnue");
            }

            socket.close();
        }
    }
}