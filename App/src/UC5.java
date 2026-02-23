import java.util.*;
public class UC5 {
    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome Checker Management System");
        System.out.println("Version: 5.0");
        System.out.println("System initialized successfully");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word:");
        String input = sc.next();
        Stack<Character> stack=new Stack<>();
        for(char c:input.toCharArray()){
            stack.push(c);
        }
        boolean isPalindrome=true;
        for(char c:input.toCharArray()){
            if(stack.pop() != c){
                isPalindrome=false;
                break;
            }
        }
        System.out.println("Is Palindrome?"+isPalindrome);
    }
}

