import java.util.Scanner;

public class pattern1 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int r=scan.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=r;j++){
                System.out.print("*");
                } 
                System.out.print("\n");   
        }
    }
    
}
