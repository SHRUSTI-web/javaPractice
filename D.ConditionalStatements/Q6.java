import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
         System.out.println("Enter 3 numbers");
         int a=sc.nextInt();
         int b=sc.nextInt();
         int c=sc.nextInt();

         int largest , smallest;
         if(a>b){
            if(a>c){
                largest =a;
                smallest=(b<c)?b:c;
            }else{
                largest =c;
                smallest=b;
            }
         }else{
            if(b>c){
                largest =b;
                smallest=(a<c)?a:c;
            }else{
                largest=c;
                smallest=a;
            }
         }
         System.out.println("Largest:"+largest);
         System.out.println("Smallest:"+smallest);
    }
}
