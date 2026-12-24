import java.util.Scanner;

public class QuotientAndRemainder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number1 = input.nextInt();
        int number2 = input.nextInt();

        if (number2 == 0) {
            System.out.println("Invalid input");
            return;
        }

        int quotient = number1 / number2;
        int remainder = number1 % number2;
        System.out.printf("The quotient is %s and remainder is %s for %s and %s%n",
                quotient, remainder, number1, number2);
    }
}
