package com.example.rpc;

import java.io.*;
import java.net.Socket;

public class RPCClient {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public RPCClient(String host, int port) throws IOException {
        socket = new Socket(host, port);
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);
    }

    private Double call(String method, double... params) {
        try {
            Request req = new Request(method, params);
            out.println(req.serialize());

            Response res = Response.deserialize(in.readLine());

            if (res.error != null) throw new RuntimeException(res.error);

            return res.result;

        } catch (Exception e) {
            throw new RuntimeException("RPC error: " + e.getMessage());
        }
    }

    public double addition(double a, double b) {
        return (double) call("addition", a, b);
    }

    public double soustraction(double a, double b) {
        return (double) call("soustraction", a, b);
    }

    public double multiplication(double a, double b) {
        return (double) call("multiplication", a, b);
    }

    public double division(double a, double b) {
        return (double) call("division", a, b);
    }
}
