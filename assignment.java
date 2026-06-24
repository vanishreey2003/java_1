import java.util.Scanner;

public class assignment {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter two integers (a and b): ");
        int a = scanner.nextInt(); // Read an integer value for a
        int b = scanner.nextInt(); // Read an integer value for b
        System.out.println("Before assignment: a = " + a + ", b = " + b);

        // Using assignment operator
        a = b; // a now holds the value of b

        System.out.println("After assignment: a = " + a + ", b = " + b);
        scanner.close();
    }
}