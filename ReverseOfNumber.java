import java.util.*;
public class ReverseOfNumber {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        int rem =0;
        while(n!=0){
            rem = n%10;
            n/=10;
            System.out.println(rem);
        }
    }
}
