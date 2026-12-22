package day2;
import java.util.Scanner;
public class program1{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Input:");

        int num = sc.nextInt();
        int sum=0;

        while(num!=0){
            sum+=num%10;
            num/=10;
        }

        System.out.println(sum);
    }
}