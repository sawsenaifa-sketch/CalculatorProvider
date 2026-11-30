package org.example;

import org.example.Calculator.ws.CalculatorInterface;
import org.example.Calculator.ws.CalculatorService;

public class Client {
    public static void main(String[] args) {
        CalculatorService service = new CalculatorService();
        CalculatorInterface calculator = service.getCalculatorImplementationPort();

        double a = 10;
        double b = 5;

        System.out.println(a + " + " + b + " = " + calculator.add(a, b));
        System.out.println(a + " - " + b + " = " + calculator.sub(a, b));
        System.out.println(a + " * " + b + " = " + calculator.mul(a, b));
        System.out.println(a + " / " + b + " = " + calculator.div(a, b));

        try {
            System.out.println("Test division par zero : " + calculator.div(10, 0));
        } catch (Exception e) {
            System.out.println("Exception attrapee : " + e.getMessage());
        }
    }
}
