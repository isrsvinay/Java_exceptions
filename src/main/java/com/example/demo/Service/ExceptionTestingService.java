package com.example.demo.Service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;

@Service
public class ExceptionTestingService {

    public int calculator(int a, int b, String operation) throws IOException {
        switch(operation){
            case "addition" :
                return a+b;

            case "substraction" :
                return a-b;

            case "multiplication" :
                return a*b;

            case "Division" :
                try{
                    return a/b;
               }
                catch(ArithmeticException e){
                    throw new ArithmeticException("Divided by zero is not allowed");
                }

            default:
                System.out.println("Invalid operation");
                throw new IOException("Invalid operation");


        }

    }
}
