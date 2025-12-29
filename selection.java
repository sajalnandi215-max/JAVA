import java.util.Scanner;

public class selection {
    public static void prrintArry(int arr[]) {
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println(("input thr size of the array:"));
        int n=scan.nextInt();
        int arr[]=new int[n];
        System.out.println(("Enter  the element of the array: "));
        for(int i=0;i<n;i++){
            arr[i]=scan.nextInt();
        }
        // for(int i=0;i<n;i++){
        //     System.out.print(arr[i]+" ");
        // }
        System.out.print("the shorted array is:");
        for(int i=0;i<arr.length-1;i++){
            int smallest=i;
            for(int j=i+1;j<arr.length;j++){
                 if(arr[smallest]>arr[j]){
                    smallest=j;
                 }
            }
            int temp=arr[smallest];
            arr[smallest]=arr[i];
            arr[i]=temp;
        }

        prrintArry(arr);
    }
}
