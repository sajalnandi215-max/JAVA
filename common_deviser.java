import java.util.Scanner;

public class common_deviser {
    public static int common(int n1,int n2){
        int i=1;
        while (i<=n1) {
            if(n1%i==0){
                System.out.print(i+" ");
            }
            i=i+1;
            
        }
        System.out.println();
        int j=1;
        while (j<=n2) {
            if(n2%j==0){
                System.out.print(j+" ");
            }
            j=j+1;
            
        }
        for(int k=1;k<=i;k++){
            for(int l=1;l<=j;j++){
                if(i==j){
                    System.out.println(i);
                }
            }
        }
        return i;
        
    }
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        int n1=scan.nextInt();
        int n2=scan.nextInt();
        int comon=common(n1, n2);
        System.out.println(comon);
    }
}
