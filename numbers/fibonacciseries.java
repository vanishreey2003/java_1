package numbers;

import java.util.Scanner;

public class fibonacciseries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int n1=0,n2=1;
        int i=1;
        while (i<=n) {
            System.out.println(n1 + " ");
            int temp = n1 + n2;
            n1 = n2;
            n2 = temp;
            i++;
        }
        }
}
