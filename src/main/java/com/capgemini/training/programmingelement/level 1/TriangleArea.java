import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double baseCm = input.nextDouble();
        double heightCm = input.nextDouble();

        double cmPerInch = 2.54;
        double squareCm = baseCm * heightCm / 2;
        double squareInches = squareCm / (cmPerInch * cmPerInch);
        System.out.printf("The area is %s square inches and %s square centimeters%n",
                squareInches, squareCm);
    }
}
