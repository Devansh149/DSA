import java.util.Scanner;
public class index{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        boolean flag=true;
        do{
            System.out.print("Enter 1 to continue and 0 to exit:");
            int num=sc.nextInt();
            if(num==1){
                System.out.println("Hello");
            }
            else if(num==0){
                flag=false;
            }
            else{
                System.out.println("Enter valid option");
            }
        }
        while(flag);
       
    }
}