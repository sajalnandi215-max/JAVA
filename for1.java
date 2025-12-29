import java.util.Scanner;

public class for1 {
    public static void main(String[] args) {
    Scanner scan=new Scanner(System.in);
    System.out.println("enter the size of the array");
    int n=scan.nextInt();
    int arr[]=new int[n];
    for(int i=0;i<n;i++){
        arr[i]=scan.nextInt();
    }
    for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]);
    }
    System.out.println();
    System.out.println(arr.length);
    }
}
