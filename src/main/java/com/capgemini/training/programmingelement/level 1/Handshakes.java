import java.util.Scanner;

public class Handshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numberOfStudents = input.nextInt();

        long handshakes = (long) numberOfStudents * (numberOfStudents - 1) / 2;
        System.out.printf("The maximum number of handshakes is %s%n",
                handshakes);
    }
}
