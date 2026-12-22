package day3;
import java.util.Scanner;
public class program1 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Input:");
        int num=sc.nextInt();
        int original=num,result=0;
        int digit=String.valueOf(num).length();

        while(original!=0){
            int rem=original%10;
            result+=Math.pow(rem,digit);
            original/=10;
        }

        if(result==num){
            System.out.println(" Amstrong");
        }else{
            System.out.print("Not Amstrong");
        }
    }
}
