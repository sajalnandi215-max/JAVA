import java.util.Scanner;

public class array_marks {
    public static void main(String[] args) {
    Scanner var = new Scanner(System.in);
    System.out.print("enter the number of subjects that you want to add:");
    int n=var.nextInt();
    int array[]=new int[n];
    System.out.println("enter the numbers of the subjects:");
    for(int i=0;i<n;i++){
        array[i]=var.nextInt();
    }
    System.out.print("the number of the subjects are:");
    for(int i=0;i<n;i++){
        System.out.print(array[i]+" ");
    }
  }      
}  
