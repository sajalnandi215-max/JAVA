import java.util.Scanner;

public class odd_sum {
    public static int oddd(int n){
        int sum=0;   
        for (int i=1;i<=n;i++){
            if(i%2!=0){
            sum=sum+i;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the number up to which you want to fid the odd sum:");
        int n=scan.nextInt();
        int value=oddd(n);
        System.out.println("sum of odd numbers up to "+n+"="+value);
    }
}
