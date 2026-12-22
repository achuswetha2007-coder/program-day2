package day3;

public class program3 {
    public static void main(String[]args){
        int num=145,original=num,sum=0;

        while(original!=0){
            int digit=original%10;
            int fact =1;
            for(int i=1;i<=digit;i++){
                fact*=i;
            }
            sum+=fact;
            original/=10;
        }
        if(sum==num){
            System.out.print("Strong");
        }else{
            System.out.print("Not Strong");
        }
    }
    
}
