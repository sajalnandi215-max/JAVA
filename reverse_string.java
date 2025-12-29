import java.util.Scanner;

public class reverse_string {
    public static void main(String[] args) {
        Scanner scan =new Scanner(System.in);
        System.out.println("eenter your string:");
        String st=scan.nextLine();
        String str="";
        for(int i=st.length()-1;i>=0;i--){
            str=str+st.charAt(i);
            
        }
        System.out.print(str);
    }
}
