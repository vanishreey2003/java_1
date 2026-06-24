import java.util.Scanner;

public class bitwise {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt(); // 5 in decimal (0101 in binary)

        System.out.print("Enter second number: ");
        int b = sc.nextInt(); // 3 in decimal (0011 in binary)

        System.out.println("Bitwise AND (a & b): " + (a & b)); // 0001 (1 in decimal)
        System.out.println("Bitwise OR (a | b): " + (a | b)); // 0111 (7 in decimal)
        System.out.println("Bitwise XOR (a ^ b): " + (a ^ b)); // 0110 (6 in decimal)
        System.out.println("Bitwise NOT (~a): " + (~b)); // 1010 (-6 in decimal)
        System.out.println("Left Shift (a << 2): " + (a << 2)); // 1010 (10 in decimal)
        System.out.println("Right Shift (a >> 1): " + (b >> 1)); // 0010 (2 in decimal)
    }
}
