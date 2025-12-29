import java.util.Scanner;

public class try_angle_num {
    public static void main(String[] args) {
        Scanner scan=new Scanner((System.in));
        System.out.println("Enter the number up to which you want to print that triangle:");
        int x=scan.nextInt();
        for(int i=0;i<=x;i++){
            for(int j=0;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
