import java.util.Scanner;

public class NaturalSumFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a natural number");
            return;
        }
        long sum = 0;
        for (long i = 1; i <= number; i++) {
            sum += i;
        }
        long formula = number * (number + 1L) / 2;
        System.out.println("Loop: " + sum);
        System.out.println("Formula: " + formula);
        System.out.println("Match: " + (sum == formula));
    }
}
