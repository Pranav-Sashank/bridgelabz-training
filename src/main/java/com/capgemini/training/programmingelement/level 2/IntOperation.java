import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        if (b == 0) {
            System.out.println("Invalid input");
            return;
        }

        int result1 = a + b * c;
        int result2 = a * b + c;
        int result3 = c + a / b;
        int result4 = a % b + c;
        System.out.printf("The results of int operations are %s, %s, %s and %s%n",
                result1, result2, result3, result4);
    }
}
