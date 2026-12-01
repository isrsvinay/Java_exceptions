package com.example.demo.controller;
import java.io.IOException;
import java.util.Scanner;

import com.example.demo.Service.ExceptionTestingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestController
@RequestMapping(path = "/exception")
public class ExceptionTestingController {

    @Autowired
    private ExceptionTestingService exceptionTestingService;

    @PostMapping(value = "/calculate")
    public ResponseEntity<?> calculate(@RequestParam int x, @RequestParam int y, @RequestParam String operation) {
        try {
            Integer ans = exceptionTestingService.calculator(x, y, operation);
            return ResponseEntity.ok(ans);
        }catch (IOException e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getMessage());

        } catch (ArithmeticException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<String> handleTypeMismatch(
            MethodArgumentTypeMismatchException e) {

        return ResponseEntity
                .badRequest()
                .body("Invalid input: " + e.getName()
                        + " must be an integer");
    }
}