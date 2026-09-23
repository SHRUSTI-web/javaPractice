import java.util.Scanner;

public class calci {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter operator");
        int choice =sc.nextInt();
        System.out.println("Enter 2 integers");
        int a = sc.nextInt();
        int b = sc.nextInt();
        switch(choice) {
            case 1:
                System.out.println(a+b);
                break;
            case 2:
                System.out.println(a-b);    
                break;
            case 3:
                System.out.println(a*b);
                break;
            case 4:
            System.out.println(a/b);
                break;
            default:
                System.out.println("invalid");      
        }
}

}