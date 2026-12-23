package day4;

public class program5 {
    public static void main(String[]args){
        String text = "hello";
        String reversed ="";

        for(int i=text.length()-1;i>=0;i--){
            reversed+=text.charAt(i);
        }
        System.out.println(reversed);
    }
    
}
