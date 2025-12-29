import java.util.*;

public class greater {
    public static void main(String[] arg){
        Scanner scan=new Scanner(System.in);
        System.out.print("enter the numbera:");
        int a=scan.nextInt();
        System.out.print("enter the number b:");
        int b=scan.nextInt();
        if(a==b){
            System.out.println("a  and b are equalr");
        }else{
            if(a>b){
                System.out.println("a is greater number");
            }else{
                System.out.println("b is greater number");
            }
        }
            
        
    }
}
