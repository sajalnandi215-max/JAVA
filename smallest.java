import java.util.Scanner;

public class smallest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int n = scan.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = scan.nextInt();
        }

        System.out.println("Array elements:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // Find smallest element
        int small = arr[0]; // correct placement
        for (int i = 1; i < n; i++) {
            if (arr[i] < small) {
                small = arr[i];
            }
        }

        System.out.println("\nThe smallest element in the array is: " + small);
    }
}

        
    

