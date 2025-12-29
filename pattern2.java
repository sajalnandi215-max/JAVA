import java.util.Scanner;

public class pattern2 {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the number of rows:");
        int r=scan.nextInt();
        System.out.println("enter the number of column:");
        int c=scan.nextInt();
        for(int i=1;i<=r;i++){
            for(int j=1;j<=c;j++){
                if(i==1 || i==r ||j==1||j==c){
                  System.out.print("*");
                }else{
                    System.out.print(" ");
                }
                
            }
            System.out.print("\n");
        }
    }
}
