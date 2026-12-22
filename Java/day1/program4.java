import java.util.Scanner;
public class program4 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
        int num =sc.nextInt();
        int rev=0;
        int original=num;

        while(num!=0){
            int digit = num%10;
            rev=rev*10+digit;
            num=num/10;
        }

        if(original==rev){
            System.out.print("Pallindrome");
        }else{
            System.out.print("Not Pallindrome");
        }
    } 
     
}
