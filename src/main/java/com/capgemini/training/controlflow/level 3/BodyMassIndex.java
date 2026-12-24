import java.util.Scanner;

public class BodyMassIndex {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double weight = input.nextDouble();
        double heightCm = input.nextDouble();

        if (weight <= 0 || heightCm <= 0) {
            System.out.println("Invalid input");
            return;
        }
        double heightMeters = heightCm / 100;
        double bmi = weight / (heightMeters * heightMeters);
        String status;
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25) {
            status = "Normal";
        } else if (bmi < 40) {
            status = "Overweight";
        } else {
            status = "Obese";
        }
        System.out.printf("BMI: %.1f%nStatus: %s%n", bmi, status);
    }
}
