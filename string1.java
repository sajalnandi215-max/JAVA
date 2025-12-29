import java.util.Scanner;

public class string1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your 1st string");
        String str1=sc.nextLine();
        System.out.println("Enter your 2nd string");
        String str2=sc.nextLine();
        String neww = str1+" "+str2;
        System.out.println(neww);
        System.out.println(neww.length());
    }
}
