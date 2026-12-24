import java.util.Scanner;

public class CountdownFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();

        for (int counter = number; counter >= 1; counter--) {
            System.out.println(counter);
        }
    }
}
