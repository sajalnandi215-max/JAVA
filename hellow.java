import java.util.Scanner;
public class hellow {
    public static void main(String[] args) {
        System.out.println("Enter your name :");
        Scanner sc = new Scanner(System.in);
        String name= sc.nextLine();
        System.out.println("hellow  "+name);
        
        while (true) {
            System.out.print("Enter your age:");
            int age =sc.nextInt();

            if (age == -1) {
                System.out.println("Program exited.");
                break;
            }

            if (age>=18) {
                System.out.println("You are aligible for Voating");
                
            }else{
                System.out.println("You are not aligible");
            }
            
        }
        sc.close();
  }
}
