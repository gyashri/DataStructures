import java.util.*;
public class GCDLCM {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number1");
        int num1 = sc.nextInt();
        System.out.println("Enter number2");
        int num2 = sc.nextInt();
        int smaller;
        int greater;
        if(num1>num2){smaller = num2;greater = num1;}
        else {smaller = num1 ; greater = num2;}
    //   for(int i=smaller ; i>2;i--){ 
    //     if(smaller % i ==0 && greater % i ==0){
    //         System.out.println("GCD is "+ i);
    //         break; //PseudoCode 
    //     }
    //   }
    int rem =1 , ans=0;
      while(rem >0){
        rem = greater % smaller;
        if(rem==0){
            System.out.println(" GCD of "+ num1 + "and "+ num2 + "is" + smaller );
            ans = smaller;
            break;
        }
        greater = smaller;  // Logic is n1 / n2 nd then divisor will become reminder of (n1 , n2) 
        smaller = rem;
      }
      int lcm = (num1 * num2)/ans;
      System.out.println("Lcm is : " + lcm);
    }
}
