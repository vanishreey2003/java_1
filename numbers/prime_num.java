package numbers;

import java.util.Scanner;

public class prime_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int n = sc.nextInt();

        boolean temp = true;
        if (n<2) {
            temp = false;
        } else {
            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    temp = false;
                    break;
                }
            }

            if (temp==true) {
                System.out.println(n + " is prime number");
            } else {
                System.out.println(n + " is not prime number");
            }
        }

    }
}