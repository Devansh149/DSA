import java.util.Scanner;
public class index{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Guess Game:");
        int choice;
        int guess=7;
        do{
            System.out.print("Enter 1 to continue and 0 to exit:");
            choice =sc.nextInt();
            if(choice==1){
                System.out.println("Guess a number between(1-10)");
                int num=sc.nextInt();
                if(num<1 || num >15){
                    System.out.println("Number should be between 1 and 10");
                }
                else if(num<guess){
                    System.out.println("Guess higher");
                }
                else if(num>guess){
                    System.out.println("Guess Lower");
                }
                else if(num==guess){
                    System.out.println("Correct Guess");
                    break;
                }
            }
            if(choice!=0){
                System.out.println("Incorrect choice");
            }
            
        }
        while(choice!=0);
    }
}