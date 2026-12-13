
package com.example.calculator;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Calculator calculator = new Calculator();
        Scanner scanner = new Scanner(System.in);

        System.out.println("===== JAVA CALCULATOR =====");

        System.out.print("Enter first number: ");
        double a = scanner.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = scanner.next().charAt(0);

        System.out.print("Enter second number: ");
        double b = scanner.nextDouble();

        try {
            double result = calculator.calculate(a, b, operator);
            System.out.println("Result: " + result);
        } catch (RuntimeException e) {
            System.out.println("Error: " + e.getMessage());
        }

        scanner.close();
    }
}
