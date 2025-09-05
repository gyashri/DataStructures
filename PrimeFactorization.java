import java.util.*;
public class PrimeFactorization {
    public static boolean isPrime(int n){
        for(int i=2;i<n;i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        for(int i=2;i<=num;i++){
            if(isPrime(i)){ //Actually you can directly run a loop , you don't have to check prime or not . 
            while(num % i ==0 ){
                System.out.print(i + " ");
                num/=i;
            }
        }
        }

    }
}
