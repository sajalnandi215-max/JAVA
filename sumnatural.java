import java.util.Scanner;

public class sumnatural{
    public static void main(String[] arg){
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the number upto which you wan t to find the sum:");
        int n=scan.nextInt();
        int sum=0;
        for(int i=0;i<=n;i++){
            sum=sum+i;
        
        }
        System.out.println(sum);
    }
}