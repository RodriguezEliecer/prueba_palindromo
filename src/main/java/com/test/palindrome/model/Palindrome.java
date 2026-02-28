package com.test.palindrome.model;

public class Palindrome {
    private String originalText;
    private boolean isPalindrome;

    public Palindrome(String originalText) {
        this.originalText = originalText;
    }

    public String getOriginalText() { return originalText; }

    public boolean isPalindrome() { return isPalindrome; }

    public void setPalindrome(boolean palindrome) { isPalindrome = palindrome; }
}