import java.math.BigInteger;
import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int power = input.nextInt();

        if (number <= 0 || power < 0) {
            System.out.println("Invalid input");
            return;
        }
        BigInteger result = BigInteger.ONE;
        BigInteger base = BigInteger.valueOf(number);
        int i = 0;
        while (i < power) {
            result = result.multiply(base);
            i++;
        }
        System.out.println(result);
    }
}
