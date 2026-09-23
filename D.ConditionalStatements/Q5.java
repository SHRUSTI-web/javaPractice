import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
         Scanner sc=new Scanner (System.in);
         System.out.println("Enter a colour");
         String red= sc.nextLine();
         String yellow = sc.nextLine();
         String green= sc.nextLine();
         if(red.equals("Red")){
            System.out.println("STOP");
         }else if (yellow.equals("Yellow")) {
             System.out.println("GET READY");
         }else if (green.equals("Green")){
            System.out.println("GO");
         }else{
            System.out.println("Invalid colour");
         }
    }
}
