import java.math.BigInteger;
import java.util.Scanner;

public class PowerFor {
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
        for (int i = 0; i < power; i++) {
            result = result.multiply(base);
        }
        System.out.println(result);
    }
}
