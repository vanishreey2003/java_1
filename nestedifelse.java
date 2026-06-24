import java.util.Scanner;

public class nestedifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the values for a b and c: ");
        int a = sc.nextInt();// a = 4
        int b = sc.nextInt();// b = 2
        int c = sc.nextInt();// c = 8
        if (a > b) {
            if (a > c) {
                System.out.println(a + " is largest");
            } else {
                System.out.println(c + " is largest");
            }
        } else {
            if (b > c) {
                System.out.println(b + " is largest");
            } else {
                System.out.println(c + " is largest");

            }
        }
    }
}
