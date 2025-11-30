package com.example.impl;
import com.example.service.calcul_service_interface;

public class calcul_service_impl implements calcul_service_interface {
        @Override
    public double addition(double a, double b) {
        return a + b;
    }

    @Override
    public double multiplication(double a, double b) {
        return a * b;
    }

    @Override
    public double soustraction(double a, double b) {
        return a - b;
    }

    @Override
    public double division(double a, double b) {
        if (b == 0) throw new RuntimeException("Division par zéro !");
        return a / b;
    }
}
