import java.util.*;

public class UC9 { 
    static boolean isPalindrome(String str, int start, int end) {
        if (start >= end) {
            return true;
        } 
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }
        return isPalindrome(str, start + 1, end - 1);
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Palindrome Checker Management System");
        System.out.println("Version: 9.0");
        System.out.println("System initialized successfully");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word:");
        String input = sc.next();
        boolean result = isPalindrome(input, 0, input.length() - 1);
        System.out.println("Is Palindrome? : " + result);
    }
}
