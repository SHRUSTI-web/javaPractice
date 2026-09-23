import java.util.Scanner;
public class Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double c=sc.nextDouble();

        if(a+b>c && b+c>a && a+c>b){
            System.out.println("Valid Triangle");
            if(a==b && b==c){
             System.out.println("Equilateral Triangle");    
            }else if (a==b ||b==c||a==c){
              System.out.println("Isosceles Triangle");   
            }else{
                System.out.println("Scalene Triangle");
            }
        }else{
            System.out.println("Invalid");
        }
}
}


