import java.util.Scanner;

public class insertion {
    public static void prrintArry(int arr[]) {
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        System.out.println("enter the size of the array: ");
        Scanner scan =new Scanner(System.in);
        int n=scan.nextInt();
        int arr[]=new int[n];
        System.out.println("ente the ellements of the array");
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        for(int i=1;i<arr.length;i++){
            int current=arr[i];
            int j=i-1;
            while ( (j>=0 && current<arr[j])) {
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=current;
        }
        prrintArry(arr);
    }
}
