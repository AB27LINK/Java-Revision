package If_else;
import java.util.Scanner;
public class Quadrant_Checker {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x coordinate: ");
        int x = sc.nextInt();
        System.out.print("Enter y coordinate: ");
        int y = sc.nextInt();
        System.out.println("The coordinate is: "+"("+x+","+y+")");
        if(x>0 && y>0) System.out.println("The coordinate is present in first quadrant");
        else if (x==0 && y==0) {
            System.out.println("The coordinate is present at origin");
        }
        else if (x<0 && y<0) {
            System.out.println("The coordinate is present in third quadrant");
        }
        else if (x<0 && y>0) {
            System.out.println("The coordinate is present second quadrant");
        }
        else System.out.println("The coordinate is present in fourth quadrant");
    }
}
