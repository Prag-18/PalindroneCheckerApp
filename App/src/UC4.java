import java.util.*;
public class UC4 {
    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome Checker Management System");
        System.out.println("Version: 4.0");
        System.out.println("System initialized successfully");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word:");
        String input = sc.next();
        char[] charr = input.toCharArray();
        int st = 0;
        int end = input.length() - 1;
        boolean flag = true;
        while (st <= end) {
            if (charr[st] != charr[end]) {
                flag = false;
                break;
            }
            st++;
            end--;
        }
        System.out.println("Is Palindrome?" + flag);

    }
}

