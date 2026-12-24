import java.util.Scanner;

public class ParkRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double side1 = input.nextDouble();
        double side2 = input.nextDouble();
        double side3 = input.nextDouble();

        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            System.out.println("Invalid input");
            return;
        }

        double targetMeters = 5000;
        double perimeter = side1 + side2 + side3;
        int rounds = (int) Math.ceil(targetMeters / perimeter);
        System.out.printf("The athlete must run %s full rounds to complete at least 5 km%n",
                rounds);
    }
}
