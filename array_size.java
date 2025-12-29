import java.util.Scanner;

public class array_size {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        System.out.println("enter the size of thwe array:");
        int n=scan.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("enter  array "+(i+1)+":");
            array[i]=scan.nextInt();
        }
        for(int i=0;i<n;i++){
            System.out.println(array[i]);
        }
    }
}
