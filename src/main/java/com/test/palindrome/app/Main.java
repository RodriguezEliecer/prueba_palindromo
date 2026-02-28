package com.test.palindrome.app;

import com.test.palindrome.model.Palindrome;
import com.test.palindrome.service.PalindromeService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PalindromeService service = new PalindromeService();

        System.out.println("--- COMPROBAR PALINDROMOS ---");
        System.out.print("Ingrese una palabra o frase: ");

        try {
            String input = scanner.nextLine();
            Palindrome palindrome = new Palindrome(input);

            service.checkPalindrome(palindrome);

            if (palindrome.isPalindrome()) {
                System.out.println("Resultado: Es un palíndromo.");
            } else {
                System.out.println("Resultado: NO es un palíndromo.");
            }
        } catch (Exception e) {
            System.out.println("Error al procesar la entrada: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}