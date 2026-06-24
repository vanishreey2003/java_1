import java.util.Scanner;

public class switchprgm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the traffic color: ");
        char c = sc.next().charAt(0);
        switch (c) {
            case 'R':
                System.out.println("Stop");
                break;
            case 'Y':
                System.out.println("Ready");
                break;
            case 'G':
                System.out.println("Go");
            default:
                break;
        }
    }
}
