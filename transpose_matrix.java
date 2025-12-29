import java.util.Scanner;

public class transpose_matrix {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        System.out.print("enter the number of rows: ");
        int r=scan.nextInt();
        System.out.print("enter the number of column: ");
        int c=scan.nextInt();
        int array[][]=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print("enter the array element array"+"["+i+"]"+"["+j+"]"+"=");
                array[i][j]=scan.nextInt();
            }
        }
        System.out.println("the given matrix is:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
        System.out.println("transpose of the matrix:");
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(array[j][i]);
            }
            System.out.println();
        }

    }
}
