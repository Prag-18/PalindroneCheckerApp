import java.util.*;
class PalindromeChecker {
    public boolean checkPalindrome(String input) {
        input = input.toLowerCase();
        int start = 0;
        int end = input.length() - 1;
        while (start < end) {

            if (input.charAt(start) != input.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}

public class UC11 {
    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome Checker Management System");
        System.out.println("Version: 11.0");
        System.out.println("System initialized successfully");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word:");
        String input = sc.next();
        PalindromeChecker checker = new PalindromeChecker();
        boolean result = checker.checkPalindrome(input);
        System.out.println("Is Palindrome? : " + result);
    }
}
