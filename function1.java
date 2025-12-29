import java.util.Scanner;

public class function1 {
    public static void hello(String name){
        System.out.println(name+"   hi");
        return ;
    }
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String x=scan.nextLine();
        hello(x);
    }
}
