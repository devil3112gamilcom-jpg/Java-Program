import java.util.Scanner;

public class SumOfTwoNO{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter any two numbers: ");
        int x=sc.nextInt();
        int y=sc.nextInt();
        int sum=x+y;
        System.out.println("Sum of two numbers is: "+sum);
    }
}