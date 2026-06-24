import java.util.Scanner;

public class grade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total marks(/100): ");
        int m = sc.nextInt();
        switch (m / 10) {
            case 10:
            case 9:
            case 8:
                System.out.println("Distinction");
                break;
            case 7:
                System.out.println("First Class");
                break;
            case 6:
            case 5:
            case 4:
                System.out.println("Pass");
                break;
            default:

                break;
        }
    }
}
