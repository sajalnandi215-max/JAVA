import java.util.Scanner;

public class two_ {
    public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
       System.out.print("enter the size of the row:");
       int r=scan.nextInt();
       System.out.print("enter the size of the column:");
       int c=scan.nextInt();
       int array[][]=new int[r][c];
       for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            System.out.print("enter the element arr"+"["+i+"]"+"["+j+"] :");
            array[i][j]=scan.nextInt();
        }
       }
       for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            System.out.print(array[i][j]);
            }
            System.out.println(  );
       }
    }
}
