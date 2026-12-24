import java.util.Scanner;

public class InterestCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double time = input.nextDouble();

        double interest = principal * rate * time / 100;
        System.out.printf("The simple interest is %s for principal %s, rate of interest %s and time %s%n",
                interest, principal, rate, time);
    }
}
