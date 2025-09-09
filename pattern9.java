import java.util.*;
public class pattern9 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of lines");
        int n = sc.nextInt();
        int s1=1 , s2=n;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(j==s1 || j==s2){
                    System.out.print("*");
                }
                else
                System.out.print(" _ ");
            }
            if(i<= n/2){
                s1++;s2--;
            }
            else{
                s1--;s2++;
            }
            System.out.println();
        }
    }
}
