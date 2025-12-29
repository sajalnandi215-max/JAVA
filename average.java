import java.util.Scanner;

public class average {
    public static int avg(int n1,int n2,int n3){
       int  average =(n1+n2+n3)/3;
       System.out.println("average of the three numbers="+average);
       return average;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the 1st number:");
        int n1=scan.nextInt();
        System.out.print("enter the 2nd number:");
        int n2=scan.nextInt();
        System.out.print("enter the 3rd number:");
        int n3=scan.nextInt();
        int avgg=avg(n1,n2,n3);
        
    }
}
