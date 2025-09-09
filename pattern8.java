import java.util.*;
public class pattern8 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of lines");
        int n = sc.nextInt();
        for(int i=n;i>=1;i--){
            for(int j=1;j<=n;j++){
                if(i==j)
                    System.out.print("*");
                else
                    System.out.print("_");
            }
            System.out.println();
        }
    }
}
