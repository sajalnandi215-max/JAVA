import java.util.Scanner;

public class power {
    public static int power(int x,int n){
        int powerr=1;
        for(int i=1;i<=n;i++){
           powerr= powerr*x;
        }
        
        return powerr;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int x=scan.nextInt();
        int n=scan.nextInt();
        int poww=power(x, n);
        System.out.println(poww);
    }
}
