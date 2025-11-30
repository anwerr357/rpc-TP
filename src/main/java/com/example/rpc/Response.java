package com.example.rpc;

public class Response {
    public Double result;
    public String error;

    public Response(Double result, String error) {
        this.result = result;
        this.error = error;
    }

    public String serialize() {
        if (error != null) {
            return "ERROR|" + error;
        }
        return "OK|" + result;
    }

    public static Response deserialize(String data) {
        String[] parts = data.split("\\|", 2);
        if ("ERROR".equals(parts[0])) {
            return new Response(null, parts[1]);
        }
        return new Response(Double.parseDouble(parts[1]), null);
    }
}
