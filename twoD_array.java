import java.util.Scanner;

public class twoD_array {
    public static void main(String[] args){
        Scanner scan =new Scanner(System.in);
        System.out.println("enter the row size of the array:");
        int r=scan.nextInt();
        System.out.println("enter the column size of the array:");
        int c=scan.nextInt();

        int array [][]=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
               System.out.print("array"+"["+i+"]"+"["+j+"]=");
               array[i][j]=scan.nextInt();
            }
        }
        System.out.println();
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
               System.out.print(array[i][j]+" ");
               
            }
            System.out.println();
        }
        
    }
}
