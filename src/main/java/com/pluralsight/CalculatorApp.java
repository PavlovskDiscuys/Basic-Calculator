package com.pluralsight;
import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {

    //Start of input
        Scanner input = new Scanner(System.in);



    //Enter numbers
        System.out.print("Enter first number: ");
        double firstNumber = input.nextInt();

        System.out.print("Enter second number ");
        double secondNumber = input.nextInt();
        input.nextLine();

        System.out.print("Calculation variants:/n" + " (M)ultiply /n" + "Select an option");

        input.nextLine();

        System.out.println("Multiplying Number...");
        System.out.println("The result is " + (firstNumber * secondNumber));














    }
}
