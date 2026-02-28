package com.test.palindrome.service;

import com.test.palindrome.model.Palindrome;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class PalindromeServiceTest {
    private final PalindromeService service = new PalindromeService();

    @Test
    @DisplayName("Camino feliz: Palíndromo válido con espacios y mayúsculas/minúsculas mezcladas")
    void testValidPalindrome() {
        Palindrome p = new Palindrome("Anita lava la tina");
        service.checkPalindrome(p);
        assertTrue(p.isPalindrome());
    }

    @Test
    @DisplayName("Camino alternativo: Palíndromo inválido")
    void testInvalidPalindrome() {
        Palindrome p = new Palindrome("Java es genial");
        service.checkPalindrome(p);
        assertFalse(p.isPalindrome());
    }

    @Test
    @DisplayName("Caso límite: Cadena con signos de puntuación")
    void testPunctuationPalindrome() {
        Palindrome p = new Palindrome("Aman a Panamá");
        service.checkPalindrome(p);
        assertTrue(p.isPalindrome());
    }
}