import java.util.Scanner;

public class FirstSmallest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int first = input.nextInt();
        int second = input.nextInt();
        int third = input.nextInt();

        boolean smallest = first <= second && first <= third;
        System.out.println("Is the first number the smallest? " + smallest);
    }
}
