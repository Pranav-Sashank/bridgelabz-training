import java.util.Scanner;

public class ChocolateDistribution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberOfChocolates = input.nextInt();
        int numberOfChildren = input.nextInt();

        if (numberOfChildren <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int perChild = numberOfChocolates / numberOfChildren;
        int remaining = numberOfChocolates % numberOfChildren;
        System.out.printf("The number of chocolates each child gets is %s and the number of remaining chocolates is %s%n",
                perChild, remaining);
    }
}
