import java.util.*;
public class DigitsOfNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        int temp = num;
        int digits=0;
        while(num!=0){
            num/=10;
            digits++;
        }
        int ans =0;
        int rem =0;
         
        while( digits!=0){
           ans = temp/(int)Math.pow(10 , digits-1);
            System.out.println(ans);
            temp= temp % (int)Math.pow(10 , digits-1);
            digits--;
        }
    }
}
