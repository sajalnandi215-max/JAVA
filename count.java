
import java.util.Scanner;

public class count {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the number up to which you want to find that digit:");
        int x=scan.nextInt();
        System.out.println("Ener the number that you want to find:");
         int y=scan.nextInt();
         int count=0;
        for(int i=1;i<=x;i++){
            int num=i;
            while (num>0) {
                if(num%10==y){
                    count=count+1;
                    
                System.out.println(i);   
                }
                 num/=10;
                
            }
        }
        System.out.println(count);
    }
}


