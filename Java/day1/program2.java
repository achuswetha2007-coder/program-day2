import java.util.Scanner;
public class program2 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number:");
       int n=sc.nextInt();
       int n1=sc.nextInt();
       int n2=sc.nextInt();
       
       if(n>=n1&&n>=n2){
        System.out.print("N is large");

       }else if(n1>=n&&n1>=n2){
        System.out.print("N1 is large");
       }else{
        System.out.print("N2 is large");
       }

    }
    
}
