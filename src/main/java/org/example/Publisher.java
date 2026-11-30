package org.example;

import jakarta.xml.ws.Endpoint;

public class Publisher {
    public static void main(String[] args) {
        CalculatorImplementation toBePublished = new CalculatorImplementation();
        String host = "localhost";
        int port = 8090;
        String context = "/calculator";
        String url = "http://" + host + ":" + port + context;

        Endpoint endpoint = Endpoint.publish(url, toBePublished);
        System.out.println("SOAP service published at " + url);
    }
}
