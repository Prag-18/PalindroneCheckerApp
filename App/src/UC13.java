import java.util.*;

public class UC13 { 
    static boolean stackPalindrome(String input) {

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

    static boolean dequePalindrome(String input) {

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
    static boolean twoPointerPalindrome(String input){

        int start = 0;
        int end = input.length() - 1;

        while(start < end){

            if(input.charAt(start) != input.charAt(end)){
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome Performance Analyzer");
        System.out.println("Version: 13.0");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word:");
        String input = sc.next(); 
        long start1 = System.nanoTime();
        boolean result1 = stackPalindrome(input);
        long end1 = System.nanoTime();
        long start2 = System.nanoTime();
        boolean result2 = dequePalindrome(input);
        long end2 = System.nanoTime();
        long start3 = System.nanoTime();
        boolean result3 = twoPointerPalindrome(input);
        long end3 = System.nanoTime();
        System.out.println("\n--- Results ---");
        System.out.println("Stack Result: " + result1);
        System.out.println("Stack Time: " + (end1 - start1) + " ns");
        System.out.println("\nDeque Result: " + result2);
        System.out.println("Deque Time: " + (end2 - start2) + " ns");
        System.out.println("\nTwo Pointer Result: " + result3);
        System.out.println("Two Pointer Time: " + (end3 - start3) + " ns");
    }
}
