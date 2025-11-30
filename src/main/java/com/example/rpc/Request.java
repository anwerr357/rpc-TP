package com.example.rpc;

import java.util.Arrays;
import java.util.stream.Collectors;

public class Request {
    public String method;
    public double[] params;

    public Request(String method, double[] params) {
        this.method = method;
        this.params = params;
    }

    public String serialize() {
        String paramsStr = Arrays.stream(params)
                .mapToObj(String::valueOf)
                .collect(Collectors.joining(","));
        return method + "|" + paramsStr;
    }

    public static Request deserialize(String data) {
        String[] parts = data.split("\\|");
        String method = parts[0];
        double[] params = Arrays.stream(parts[1].split(","))
                .mapToDouble(Double::parseDouble)
                .toArray();
        return new Request(method, params);
    }
}
