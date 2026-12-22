import java.util.Scanner;
public class program1{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int num = sc.nextInt();

        if(num%2==0){
            System.out.print("Even");    
        }else{
            System.out.print("Odd");
        }
    }
}