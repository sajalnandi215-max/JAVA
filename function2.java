import java.util.Scanner;


public class function2 {
    public static int sum(int a,int b){
    int sum=0;
    sum=a+b;
    return sum;
    }
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        int n1=scan.nextInt();
        int n2=scan.nextInt();
        int add=sum(n1,n2);
        System.out.println(add);
    }
}
