import java.util.Scanner;

public class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a = input.nextDouble();
        double b = input.nextDouble();
        double c = input.nextDouble();

        if (b == 0) {
            System.out.println("Invalid input");
            return;
        }

        double result1 = a + b * c;
        double result2 = a * b + c;
        double result3 = c + a / b;
        double result4 = a % b + c;
        System.out.printf("The results of double operations are %s, %s, %s and %s%n",
                result1, result2, result3, result4);
    }
}
