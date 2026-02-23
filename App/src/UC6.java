import java.util.*;
public class UC6 {
    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome Checker Management System");
        System.out.println("Version: 6.0");
        System.out.println("System initialized successfully");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word:");
        String input = sc.next();
        Stack<Character> stack=new Stack<>();
        Queue<Character> queue=new LinkedList<>();
        for(char c:input.toCharArray()){
            stack.push(c);
            queue.add(c);
        }
        boolean isPalindrome=true;
        while(!queue.isEmpty()){
            if(queue.remove()!=stack.pop()){
                isPalindrome=false;
            }
        }
        System.out.println("Is Palindrome?:"+isPalindrome);
}
}