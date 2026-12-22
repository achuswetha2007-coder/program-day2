package day3;

public class progarm4 {
    public static void main(String[]args){
        int start=1,end=20;

        for(int i=start;i<=end;i++){
            if(i<=1)continue;
            boolean isPrime= true;

            for(int num=2;num<=Math.sqrt(i);num++){
                if(i%num==0){
                    isPrime = false;
                    break;

                }
            }
            if(isPrime){
                System.out.print(i+" ");
            }
        }
    }
    
}
