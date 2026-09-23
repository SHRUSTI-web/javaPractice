// print tables
import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter n value");
        int n=sc.nextInt();

        for(int i=1; i<=10;i++){
            System.out.println(i*n);
        }
}
}