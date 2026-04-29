package com.org;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RpnCalculator calculator = new RpnCalculator();

        System.out.println("=== Interaktywny Kalkulator RPN ===");
        System.out.println("Wpisz wyrażenie matematyczne zgodne z notacją RPN lub 'exit' aby wyjść.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            try {
                int result = calculator.evaluate(input);
                System.out.println("Wynik: " + result);
            } catch (Exception e) {
                System.out.println("Błąd: " + e.getMessage());
            }
        }

        System.out.println("Koniec pracy programu.");
        scanner.close();
    }
}