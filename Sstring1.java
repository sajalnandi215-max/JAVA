import java.util.Scanner;

public class Sstring1 {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.print("Enter your name:");
        String name=sc.nextLine();
        System.out.println("your name is: "+name);
        //CONCATINATION
     String s1=sc.nextLine();
     String s2=sc.nextLine();
     String  s=s1+s2;
     System.out.println(s);
     //LENGTH
     System.out.println(s.length());
    
    //CHAR AT
    for(int i=0;i<=s.length();i++){
        System.out.println(s.charAt(i));
      }
    
    }
}
