import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double salary = input.nextDouble();
        double bonus = input.nextDouble();

        double income = salary + bonus;
        System.out.printf("The salary is INR %s and bonus is INR %s. Hence total income is INR %s%n",
                salary, bonus, income);
    }
}
