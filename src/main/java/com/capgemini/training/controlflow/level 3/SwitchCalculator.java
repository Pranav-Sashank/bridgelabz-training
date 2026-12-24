import java.util.Scanner;

public class SwitchCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double first = input.nextDouble();
        double second = input.nextDouble();
        String op = input.next();

        switch (op) {
            case "+" -> System.out.println(first + second);
            case "-" -> System.out.println(first - second);
            case "*" -> System.out.println(first * second);
            case "/" -> {
                if (second == 0) {
                    System.out.println("Cannot divide by zero");
                } else {
                    System.out.println(first / second);
                }
            }
            default -> System.out.println("Invalid Operator");
        }
    }
}
