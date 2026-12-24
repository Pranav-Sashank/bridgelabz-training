import java.math.BigInteger;
import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number < 0) {
            System.out.println("Invalid input");
            return;
        }
        BigInteger factorial = BigInteger.ONE;
        long i = 1;
        while (i <= number) {
            factorial = factorial.multiply(BigInteger.valueOf(i));
            i++;
        }
        System.out.println(factorial);
    }
}
