import java.util.Scanner;

public class buble {
    public static void prrintArry(int arr[]) {
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
    Scanner scan =new Scanner(System.in);
    System.out.print("ennter the size of the array:");
    int n=scan.nextInt();
    int arr[]=new int[n];
    System.out.print("enter the element oof the array:");
    for(int i=0;i<n;i++){
        arr[i]=scan.nextInt();
        
    }
    System.out.println();
        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i]+" ");
        // }
        System.out.print("The shorted array is:");
    for(int i=0;i<arr.length-1;i++){
        for( int j=0;j<arr.length-i-1;j++){
            if(arr[j]>arr[j+1]){
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
            }
        }
    }
    prrintArry(arr);

    }
}
