import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {

        Scanner sc=new Scanner (System.in);
        System.out.println("enter a and b");
         int a = sc.nextInt();
         int b =sc.nextInt();
         int temp ;
         
         System.out.println("enter a and b");
         temp=a;
         a=b;
         b=temp;

         System.out.println("a="+a);
         System.out.println("b="+b);


    }
}
