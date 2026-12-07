package Loops;
import java.util.Scanner;
public class Prime_Number {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int count=0;
        for(int i=2; i<=Math.sqrt(n); i++)// A better code for TC
        {
            if (n % i == 0) {
                count = 1;
                break;
            }
        }
        if (n==1) System.out.println("Neither Composite nor Prime");
        else if(count==1){
            System.out.println("Number is not Prime");
        }
        else System.out.println("Number is Prime");
    }
}
