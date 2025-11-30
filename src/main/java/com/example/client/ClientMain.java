package com.example.client;

import com.example.rpc.RPCClient;

public class ClientMain {

    public static void main(String[] args) throws Exception {

        RPCClient client = new RPCClient("localhost", 5000);

        System.out.println("Addition : " + client.addition(10, 20));
        System.out.println("Soustraction : " + client.soustraction(50, 10));
        System.out.println("Multiplication : " + client.multiplication(6, 7));
        System.out.println("Division : " + client.division(100, 5));
    }
}
