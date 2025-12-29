import java.util.Scanner;

public class factorial {
    public static int factoriall(int a){
        int fac=1;
        if(a==0){
            System.out.println("factorial="+1);
        }else{
        for(int i=1;i<=a;i++){
            fac=fac*i;
        }
    }
        return fac;
    }
public static void main(String[] args) {
    Scanner scan =new Scanner(System.in);
    System.out.print("enter the number of which you want to find the factorial:");
    int n=scan.nextInt();
    int factorial=factoriall(n);
    System.out.println("factorial of given number "+n+" is "+factorial);
}
}
