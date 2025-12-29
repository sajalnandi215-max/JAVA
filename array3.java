import java.util.Scanner;

public class array3 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the size of the array: ");
        int n=sc.nextInt();
        System.out.println("enter the element that you  want to search in the array: ");
        int x=sc.nextInt();
        int array1[]= new int[n];
        for(int i=0;i<n;i++){
            System.out.print("element no"+(i+1)+":");
            array1[i] = sc.nextInt();
        }
        
        System.out.println();
        for(int i=0;i<n;i++){
            if(array1[i]==x){
               System.out.println("element is find in the array at "+(i+1)+" index");
                break;
            }else{
                System.out.println("not found");
                break;
            }   
        }    
    }
}
