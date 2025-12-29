import java.util.Scanner;

public class if2 {
    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        System.out.println("give your inpput:");
        int i=scn.nextInt();
        if(i==1){
            System.out.println("HELLO");
        }else if (i==2) {
            System.out.println("NAMASTA");
        }else if (i==3) {
            System.out.println("bonjur");  
        }else{
            System.out.println("some thing went wromg");
        }
    }
}
