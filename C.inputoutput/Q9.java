import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         String line;
         System.out.println("Enter line of Text(Type 'exit' to stop):");
          while (true) { 
            line =sc.nextLine();
            if(line.equalsIgnoreCase("exit")){
                break;
            }
            System.out.println("You entered:"+line);
          }
          System.out.println("Done");
        }
    }
    

