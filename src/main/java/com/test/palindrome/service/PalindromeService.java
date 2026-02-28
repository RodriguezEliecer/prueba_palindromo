package com.test.palindrome.service;

import com.test.palindrome.model.Palindrome;
import java.text.Normalizer;

public class PalindromeService {
    public void checkPalindrome(Palindrome palindrome) {
        if (palindrome == null || palindrome.getOriginalText() == null) {
            return;
        }

        // 1. Normalizar: Esto separa la letra de su tilde (á -> a + ´)
        String normalized = Normalizer.normalize(palindrome.getOriginalText(), Normalizer.Form.NFD);

        // 2. Eliminar las tildes y convertir a minúsculas
        String cleanText = normalized.replaceAll("\\p{M}", "") // Borra las tildes
                .toLowerCase()
                .replaceAll("[^a-z0-9]", ""); // Borra espacios y puntuación

        // 3. Invertir y comparar
        String reversedText = new StringBuilder(cleanText).reverse().toString();

        // 4. Resultado final
        palindrome.setPalindrome(!cleanText.isEmpty() && cleanText.equals(reversedText));
    }
}