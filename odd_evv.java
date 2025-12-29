import java.util.*;

public class odd_evv {
    public static void main(String[] arg){
        System.out.print("Enter the number:");
        Scanner scan = new Scanner(System.in);
        int x=scan.nextInt();
        if(x%2==0){
            System.out.println("even number");
        }else{
            System.out.println("odd number");
        }
    }
    
}
