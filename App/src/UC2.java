import java.util.*;
public class UC2 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter the word:");
         String input=sc.next();
         for (int i=0;i < input.length()/2;i++){
             if(input.charAt(i)!=input.charAt(input.length()-i-1)) {
                 System.out.println("Is it a palindrome? : false");
                 return;
             }
         }
        System.out.println("Is it a palindrome? : true");
    }
}

