import java.util.*;
public class UC3 {
    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome Checker Management System");
        System.out.println("Version: 3.0");
        System.out.println("System initialized successfully");
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter the word:");
         String input=sc.next();
         String st="";
         for (int i=input.length()-1;i >=0 ;i--){
              st=st + input.charAt(i);
         }
         if(input.equals(st)) {
            System.out.println("Is it a palindrome? : true");
        }
        else{
            System.out.println("Is it a palindrome? : false");
        }
    }
}

