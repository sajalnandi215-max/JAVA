import java.util.Scanner;

public class calculator {
    public static void main(String[] arg){
        Scanner scan=new Scanner(System.in);
        
        System.out.println("enter the  number:");
        int n1=scan.nextInt();
        scan.nextLine();
        System.out.println("enter the operator:");
        String s=scan.next();
        System.out.println("enter the  number:");
        int n2=scan.nextInt();
        int result=0;
        switch (s) {
            case "+":
                result=n1+n2;
                break;
            case "-":
                result=n1+n2;
                break;
            
            case "*":
                result=n1*n2;
                break;
            case "/":
                result=n1*n2;
                break;
            default:System.out.println("inpiy va;id operator...");
                break;
        }
        System.out.println("Result: " + result);
    }
}
