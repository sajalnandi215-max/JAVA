import java.util.Scanner;

public class sting_function {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter your 1st string; ");
        String str1=sc.nextLine();
        System.out.println("enter your 2nd string; ");
        String str2=sc.nextLine();
        //concatination(addition of two string:)
        System.out.println(str1+" "+str2);
        //"length" -- if we want to finnd the length of a function then we have to use the
        // .length()
        System.out.println(str1.length());
        //"CharAt"---> it is the anpther function which can print the 
        // characters which are present in a string
        for(int i=0;i<str1.length();i++){
            System.out.print(str1.charAt(i));
            
        }
        // if we want to compare two string then we use thr " compareTo()"
        // function 
        if(str1.compareTo(str2)==0){
            System.out.println("this string are equal");
        }else{
            System.out.println("not equal");
        }   
        String sub=str1.substring(2,str1.length());
        System.out.println(sub);
    }
}
