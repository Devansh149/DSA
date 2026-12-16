import java.util.Scanner;
public class index{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a character:");
        char c=sc.next().charAt(0);
        switch(c){
            case 'a','A','e','E','i','I','o','O','u','U' -> System.out.println("Vowel");  
            default -> System.out.println("Consonant");
        }
    }
}