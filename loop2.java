import java.util.Scanner;

public class loop2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the number of which you eant to print tje table:");
        int  n=scan.nextInt();
         int product=1;
        for(int i=1;i<=10;i++){
                product=n*i;
                System.out.println(product);
        }

    }
    
}
