import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 5 integers");
        double a=sc.nextInt();
        double b=sc.nextInt();
        double c=sc.nextInt();
        double d=sc.nextInt();
        double e=sc.nextInt();
        double average=a+b+c+d+e/5.0;
        System.out.printf("Average=%.2f%n", average);
    }   
}