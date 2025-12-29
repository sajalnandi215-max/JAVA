import java.util.Scanner;

public class swit{
    public static void main(String[] arg){
        System.out.print("enter your input:");
        Scanner sca=new Scanner(System.in);
        int button=sca.nextInt();
        switch (button) {
            case 1:System.out.println("hello");
                break;
            case 2:System.out.println("namsata");
                break;
            case 3:System.out.println("hi");
                break;    
            default:System.out.println("input proper values");
                break;
        }
    }
}
