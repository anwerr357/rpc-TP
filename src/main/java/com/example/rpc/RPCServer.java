package com.example.rpc;

import com.example.impl.calcul_service_impl;
import java.io.*;
import java.net.Socket;

public class RPCServer implements Runnable {

    private Socket socket;
    private calcul_service_impl service = new calcul_service_impl();

    public RPCServer(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
        ) {
            String data = in.readLine();

            Request req = Request.deserialize(data);
            Response res;

            switch (req.method) {
                case "addition":
                    res = new Response(
                            service.addition(req.params[0], req.params[1]),
                            null
                    );
                    break;

                case "multiplication":
                    res = new Response(
                            service.multiplication(req.params[0], req.params[1]),
                            null
                    );
                    break;

                case "soustraction":
                    res = new Response(
                            service.soustraction(req.params[0], req.params[1]),
                            null
                    );
                    break;

                case "division":
                    try {
                        res = new Response(
                                service.division(req.params[0], req.params[1]),
                                null
                        );
                    } catch (Exception e) {
                        res = new Response(null, e.getMessage());
                    }
                    break;

                default:
                    res = new Response(null, "Méthode inconnue.");
            }

            out.println(res.serialize());

        } catch (Exception e) {
            System.out.println("Erreur serveur RPC: " + e.getMessage());
        }
    }
}
