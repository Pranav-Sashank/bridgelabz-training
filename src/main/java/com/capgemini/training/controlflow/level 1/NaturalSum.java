import java.util.Scanner;

public class NaturalSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a natural number");
            return;
        }
        long sum = number * (number + 1L) / 2;
        System.out.println("The sum of " + number + " natural numbers is " + sum);
    }
}
