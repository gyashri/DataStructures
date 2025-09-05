import java.util.*;
public class pattern5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of lines");
        int n = sc.nextInt();
        int limit = n/2;
        for(int i=limit;i>=0;i-- ){
            for(int j=0;j<i;j++)
                System.out.print(" ");
            for(int j=1,k=1;j<=k && k<=n;k+=2){
                System.out.print("*"); j++;}
            System.out.println();
        }
    }
}
