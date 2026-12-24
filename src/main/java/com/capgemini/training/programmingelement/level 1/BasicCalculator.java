import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double number1 = input.nextDouble();
        double number2 = input.nextDouble();

        double sum = number1 + number2;
        double difference = number1 - number2;
        double product = number1 * number2;
        String quotient = number2 == 0 ? "undefined" : Double.toString(number1 / number2);
        System.out.printf("The addition, subtraction, multiplication and division results for %s and %s are %s, %s, %s and %s%n",
                number1, number2, sum, difference, product, quotient);
    }
}
