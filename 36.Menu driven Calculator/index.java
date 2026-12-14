import java.util.Scanner;
public class index{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("Menu Driven Calculator:");
            System.out.println("Press 1 for Addition");
            System.out.println("Press 2 for Subraction");
            System.out.println("Press 3 for Multiplication");
            System.out.println("Press 4 for Division");
            System.out.println("Press 5 for Exit");
            choice=sc.nextInt();

            if(choice>=1 && choice<=4){
                System.out.print("Enter number a:");
                int a=sc.nextInt();

                System.out.print("Enter number b:");
                int b=sc.nextInt();

                switch(choice){
                    case 1 -> System.out.println("Answer:"+(a+b));
                    case 2 -> System.out.println("Answer:"+(a-b));
                    case 3 -> System.out.println("Answer:"+(a*b));
                    case 4 -> {if(b==0){
                        System.out.println("Division by zero is not allowed");
                    }else{
                        System.out.println("Answer:"+(a/b));
                    }}
                    default -> System.out.println("Enter valid operator");
                }
            }
            else if(choice==5){
                System.out.println("Exiting Calculator...");
            }
            else{
                System.out.println("Enter valid choice");
            }
        }
        while(choice!=5);

    }
}