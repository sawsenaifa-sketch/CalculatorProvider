package org.example;

import jakarta.jws.WebService;

@WebService(
    endpointInterface = "org.example.CalculatorInterface",
    serviceName = "CalculatorService"
)
public class CalculatorImplementation implements CalculatorInterface {

    @Override
    public double add(double a, double b) {
        return a + b;
    }

    @Override
    public double sub(double a, double b) {
        return a - b;
    }

    @Override
    public double mul(double a, double b) {
        return a * b;
    }

    @Override
    public double div(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Erreur : Division par zero impossible !");
        }
        return a / b;
    }
}
