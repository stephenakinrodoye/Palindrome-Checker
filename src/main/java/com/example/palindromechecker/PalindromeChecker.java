package com.example.palindromechecker;

public class PalindromeChecker {

    // Public API: accept a String, convert to char[]
    public static boolean testPalindrome(String s) {
        if (s == null) return false;
        return testPalindrome(s.toCharArray(), 0, s.length() - 1);
    }

    // Core recursive method operating on the char array
    public static boolean testPalindrome(char[] a, int left, int right) {
        // Move left index forward past non-alphanumeric
        while (left < right && !Character.isLetterOrDigit(a[left])) left++;
        // Move right index backward past non-alphanumeric
        while (left < right && !Character.isLetterOrDigit(a[right])) right--;

        // Base case: crossed or met ⇒ palindrome
        if (left >= right) return true;

        // Compare current pair (case-insensitive)
        if (Character.toLowerCase(a[left]) != Character.toLowerCase(a[right])) return false;

        // Recurse toward the center
        return testPalindrome(a, left + 1, right - 1);
    }

    // Overload to match the prompt exactly: takes only a char[] (assumes full array)
    public static boolean testPalindrome(char[] a) {
        if (a == null) return false;
        return testPalindrome(a, 0, a.length - 1);
    }

    // Small demo
    public static void main(String[] args) {
        System.out.println(testPalindrome("radar"));                               // true
        System.out.println(testPalindrome("able was I ere I saw elba"));           // true
        System.out.println(testPalindrome("a man a plan a canal panama"));         // true
        System.out.println(testPalindrome("not a palindrome"));                    // false
        System.out.println(testPalindrome("No lemon, no melon."));                 // true
    }
}

