import java.util.Scanner;

public class NaturalSumWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a natural number");
            return;
        }
        long sum = 0;
        long i = 1;
        while (i <= number) {
            sum += i;
            i++;
        }
        long formula = number * (number + 1L) / 2;
        System.out.println("Loop: " + sum);
        System.out.println("Formula: " + formula);
        System.out.println("Match: " + (sum == formula));
    }
}
