import java.util.Scanner;

public class DigitCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        int count = 0;
        do {
            number /= 10;
            count++;
        } while (number != 0);
        System.out.println(count);
    }
}
