
package com.traditional.calculator;

import java.util.Scanner;

public class CalculatorApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        boolean running = true;
        

        System.out.println("===== JAVA CALCULATOR =====");
        
        while (running) {

        System.out.print("Enter first number: ");
        int a = scanner.nextInt();

        System.out.print("Enter second number: ");
        int b = scanner.nextInt();

        Calculator calculator = new Calculator(a, b);

        System.out.println("\nChoose an operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");

        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Result: " + calculator.add());
                break;

            case 2:
                System.out.println("Result: " + calculator.subtract());
                break;

            case 3:
                System.out.println("Result: " + calculator.multiply());
                break;

            case 4:
                try {
                    System.out.println("Result: " + calculator.divide());
                } catch (ArithmeticException e) {
                    System.out.println(e.getMessage());
                }
                break;
                
            case 5:
               running = false;
               System.out.println("Thank you for using Java Calculator!");
               break;
               
                

            default:
                System.out.println("Invalid choice!");
        }
        }

        scanner.close();
    }
}
