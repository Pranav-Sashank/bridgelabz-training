import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double number1 = input.nextDouble();
        double number2 = input.nextDouble();

        double temporary = number1;
        number1 = number2;
        number2 = temporary;
        System.out.printf("The swapped numbers are %s and %s%n",
                number1, number2);
    }
}
