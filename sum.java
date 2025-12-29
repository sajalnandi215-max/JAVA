import java.util.*;         // Imports Scanner class for input

public class sum {          // Class name is 'sum'
    public static void main(String[] arg){   // Main method
        Scanner scan = new Scanner(System.in); // Create Scanner object

        int a = scan.nextInt();  // Read first integer
        int b = scan.nextInt();  // Read second integer

        int sum = a + b;       // Add the two numbers

        System.out.println(sum); // Print the result
    }
}
