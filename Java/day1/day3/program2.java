package day3;

public class program2 {
    public static void main(String[]args){
        int num=28,sum=0;

        for(int i=1;i<num;i++){
            if(num%i==0){
                sum+=i;
            }
        }

        if(sum==num){
            System.out.print("perfect");
        }else{
            System.out.print("Not perefct");
        }
    }
    
}
