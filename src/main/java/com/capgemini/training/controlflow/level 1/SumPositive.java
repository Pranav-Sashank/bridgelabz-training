import java.util.Scanner;

public class SumPositive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double value = input.nextDouble();

        double total = 0.0;
        while (true) {
            if (value <= 0) {
                break;
            }
            total += value;
            value = input.nextDouble();
        }
        System.out.println(total);
    }
}
