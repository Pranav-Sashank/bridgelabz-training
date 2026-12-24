import java.util.Scanner;

public class FeetConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double distanceInFeet = input.nextDouble();

        int feetPerYard = 3, yardsPerMile = 1760;
        double yards = distanceInFeet / feetPerYard;
        double miles = yards / yardsPerMile;
        System.out.printf("The distance is %s yards or %s miles%n",
                yards, miles);
    }
}
