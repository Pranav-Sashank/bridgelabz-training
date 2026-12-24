import java.util.Scanner;

public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double perimeter = input.nextDouble();

        int sides = 4;
        double side = perimeter / sides;
        System.out.printf("The length of the side is %s for a perimeter of %s%n",
                side, perimeter);
    }
}
