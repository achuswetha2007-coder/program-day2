package day2;
import java.util.Scanner;
public class program3 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Input:");
        int n=sc.nextInt();
        long fact = 1;

        for(int i=1;i<=n;i++){
            fact*=i;
        }
        System.out.print(fact);
    }
}
