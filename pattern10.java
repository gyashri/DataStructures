import java.util.*;
public class pattern10 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of lines");
        int n = sc.nextInt();
        int s1= (n/2)+1;
        int s2 = (n/2)+1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                if(s1+j == n+1 || s2+j==n+1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" _ ");
                }
            }
            if(i<=(n/2)){
                s1--;
                s2++;
            }
            else{s1++;s2--;}
            System.out.println();
        }
    }
}
