import java.util.Scanner;
import javax.lang.model.util.ElementScanner14;
public class Q6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Subject 1 marks");
        int a=sc.nextInt();
        System.out.println("Enter Subject 2 marks");
        int b=sc.nextInt();
        System.out.println("Enter Subject 3 marks");
        int c=sc.nextInt();
        
        int total=a+b+c;
        double percentage=(total/300.0)*100;

        char grade;
        if(percentage>=90){
            grade='A';
        }else if(percentage>=80){
            grade='B';
        }else if(percentage>=70){
            grade='C';
        }else if(percentage>=60){
            grade='D';
        }else{
            grade='F';
        }
       System.out.printf("total= %d%n", total);
       System.out.printf("Percentage = %.2f%% %n",percentage);
       System.out.println("Grade = "+ grade);
    }
}
