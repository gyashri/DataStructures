import java.util.*;
public class PythogorianTriplet {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the side length a , b ,c");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int height=0;
        if(a*a == b*b + c*c || c*c == a*a + b*b || b*b == a*a + c*c ){
            System.out.println("Yes this is a pythogorian triplet");
        }
        System.out.println("No this is not a pythogorian triplet");
    }
}
