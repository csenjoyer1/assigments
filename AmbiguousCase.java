import java.util.Scanner;

public class AmbiguousCase {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Please enter a value for side a:");
        double a = keyboard.nextDouble();
        System.out.print("Please enter a value for side b:");
        double b = keyboard.nextDouble();
        System.out.print("Please enter a value for angle A:");
        double angleA = keyboard.nextDouble();
        keyboard.close();

        double h = Math.round(b * Math.sin(Math.toRadians(angleA)));

        if (angleA < 90) {
            if (a < h) {
                System.out.println("There is no triangle.");
            } else if (a == h) {
                System.out.println("There is a right triangle.");
            } else if (a > b) {
                System.out.println("There is one triangle.");
            } else if (h < a && a < b) {
                System.out.println("There are two triangles (ambiguous case)." + h);
            }
        } else if (angleA > 90) {
            if (a < b || a == b) {
                System.out.println("There is no triangle.");
            } else {
                System.out.println("There is one triangle.");
            }
        }
    }
}