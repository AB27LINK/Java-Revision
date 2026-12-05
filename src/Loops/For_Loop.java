package Loops;
import java.util.Scanner;
public class For_Loop {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        for (int i=0;i<n;i++) {
            System.out.println("Hello");
        }
    }
}
