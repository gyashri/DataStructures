import java.util.*;
public class InverseOfNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        int temp=0;
        int seq=0;
        int rem=0;
        while(n>0){
            rem = n%10;
            seq++;
            temp+= (int)Math.pow(10 , rem-1)* seq;
            n/=10;
        }
        System.out.println(temp);
    }
}
