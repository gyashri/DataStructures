import java.util.*;
public class RotateNumber {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int temp = n;
        System.out.println("How many times do you want to rotate");
        int rotate = sc.nextInt();
        int rem=0 , digit =0 , num=0;
     
        while(temp>0){
            temp /=10;
            digit++;
        }
           rotate = rotate % digit;
           if(rotate<0){
            rotate = rotate+ digit;
           }
           
        if(rotate>0){
            rem = n % (int)Math.pow(10 , rotate);
             int quo = n/ (int)Math.pow(10 , rotate);
            num = rem*(int)Math.pow(10 , digit-rotate) + quo;
        }
        System.out.println(n+" After "+rotate+" times rotation : " + num);
    }
}
