import java.util.Scanner;

public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double weight = input.nextDouble();

        double poundsPerKg = 2.2;
        double kilograms = weight / poundsPerKg;
        System.out.printf("The weight of the person in pounds is %s and in kg is %s%n",
                weight, kilograms);
    }
}
