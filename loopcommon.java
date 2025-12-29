import java.util.Scanner;

public class loopcommon {
    public static void main(String[] args) {
     Scanner scan= new Scanner(System.in);
        int n1=scan.nextInt();
        int n2=scan.nextInt();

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
        System.out.println();
        int n=n1+n2;
        for(int k=1;k<=n;k++){
            if(n1%k==0 && n2%k==0){
                System.out.print(k+" ");
            }
        }
    }
}
