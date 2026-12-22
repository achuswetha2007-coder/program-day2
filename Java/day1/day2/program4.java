package day2;
import java.util.Scanner;
public class program4 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Input:");
        int n=sc.nextInt();
        int count=0;

        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.print("Prime number");
        }else{
            System.out.print("Not Prime number");
        }
    }
}
