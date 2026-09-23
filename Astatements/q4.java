//sum of all n natural numbers
import java.util.*;
public class q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter n value");
        int n=sc.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            sum = sum+i;
        }
        System.out.println(sum);
    }
}
