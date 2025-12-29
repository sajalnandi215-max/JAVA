import java.util.Scanner;

public class array5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the size of the array:");
        int n=scan.nextInt();
        System.out.println("enter the number that you want to search in the array:");
        int x=scan.nextInt();
        int array[]=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("enter element number "+(i+1)+":");
            array[i]=scan.nextInt();
        }
        System.out.println();
        for(int i=0;i<n;i++){
            System.out.print(array[i]+" ");
        }
        System.out.println();
        for(int i=0;i<n;i++){
            if(array[i]==x){
                System.out.println("the givven number "+x+"is found in the array at index number:"+i);
            }
        }

    
}
}
