import java.util.Scanner;

public class ParityCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("The number " + number + " is not a natural number");
            return;
        }
        for (int i = 1; i <= number; i++) {
            System.out.println(i + (i % 2 == 0 ? " is even" : " is odd"));
        }
    }
}
