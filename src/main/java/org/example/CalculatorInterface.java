package org.example;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService(targetNamespace = "http://calculator.com", name = "CalculatorInterface")
public interface CalculatorInterface {

    @WebMethod
    @WebResult(name = "sumResult")
    double add(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod
    @WebResult(name = "subResult")
    double sub(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod
    @WebResult(name = "mulResult")
    double mul(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod
    @WebResult(name = "divResult")
    double div(@WebParam(name = "a") double a, @WebParam(name = "b") double b);
}
