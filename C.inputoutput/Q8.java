import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value");
        double value=sc.nextDouble();
        System.out.println("Choose(1: km to miles , 2. kg to lbs):");
        int choice =sc.nextInt();

        double result;
        if(choice==1){
            result=value*0.621371;
            System.out.printf("%2f km = %.2f miles%n",value,result);
        }else if (choice==2){
            result=value* 2.20462;
            System.out.printf("%2f kg = %.2f lbs%n",value,result);
        }else{
            System.out.println("Invalid Choice");
        }

    }
    
}
