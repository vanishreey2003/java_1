import java.util.Scanner;

public class plaind {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        int temp = n;
        int rev = 0;

        while (n > 0) {
            int digit = n % 10; // Get the last digit
            rev = (rev * 10) + digit; // Build the reversed number
            n = n / 10; // Remove the last digit
        }
        System.out.println(rev);

        if (temp == rev) {
            System.out.println("Palindrome");
        } else {
            System.out.println("not Palindrome");
        }
    }
}
