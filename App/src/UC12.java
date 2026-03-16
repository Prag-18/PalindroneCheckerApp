import java.util.*;
interface PalindromeStrategy {
    boolean checkPalindrome(String input);
}
class StackStrategy implements PalindromeStrategy {
    public boolean checkPalindrome(String input) {
        Stack<Character> stack = new Stack<>();
        for(char c : input.toCharArray()){
            stack.push(c);
        }
        for(char c : input.toCharArray()){
            if(c != stack.pop()){
                return false;
            }
        }
        return true;
    }
}
class DequeStrategy implements PalindromeStrategy {
    public boolean checkPalindrome(String input) {
        Deque<Character> deque = new ArrayDeque<>();
        for(char c : input.toCharArray()){
            deque.add(c);
        }
        while(deque.size() > 1){
            if(deque.removeFirst() != deque.removeLast()){
                return false;
            }
        }
        return true;
    }
}
class PalindromeService {
    private PalindromeStrategy strategy;
    public PalindromeService(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }
    public boolean execute(String input) {
        return strategy.checkPalindrome(input);
    }
}
public class UC12 {
    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome Checker Management System");
        System.out.println("Version: 12.0");
        System.out.println("System initialized successfully");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word:");
        String input = sc.next();
        System.out.println("Choose Strategy:");
        System.out.println("1. Stack Strategy");
        System.out.println("2. Deque Strategy");
        int choice = sc.nextInt();
        PalindromeStrategy strategy;
        if(choice == 1){
            strategy = new StackStrategy();
        } else {
            strategy = new DequeStrategy();
        }
        PalindromeService service = new PalindromeService(strategy);
        boolean result = service.execute(input);
        System.out.println("Is Palindrome? : " + result);
    }
}
