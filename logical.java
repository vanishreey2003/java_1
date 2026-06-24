import java.util.Scanner;

public class logical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first value ");
        int a = sc.nextInt();
        System.out.print("Enter second value ");
        int b = sc.nextInt();

        System.out.println("Logical AND (a > 10 && b > 5): " + (a > 10 && b > 5));
        System.out.println("Logical OR (a > 10 || b > 5): " + (a > 10 || b > 5));
        System.out.println("Logical NOT (!(a > 10)): " + !(a > 10));

    }
}
