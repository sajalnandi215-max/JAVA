import java.util.Scanner;

public class greater1 {
    public static int greater(int n1,int n2){
         int max=0;
        if(n1>n2){
            max=n1;
            System.out.println(max+" is the greaer numer");
        }else if (n2>n1){
            max=n2;
            System.out.println(n2+" is the greaer numer");
        }else{
             System.out.println(n2+" and "+n2+" are equal numer");
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the 1st number:");
        int a=scan.nextInt();
        System.out.print("enter the 2nd number:");
        int b=scan.nextInt();
        int greater_number=greater(a,b);
        
    }
}
