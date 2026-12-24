import java.util.Scanner;

public class MileageConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double km = input.nextDouble();

        double kmPerMile = 1.6;
        double miles = km / kmPerMile;
        System.out.printf("The total distance is %s miles for the given %s km%n",
                miles, km);
    }
}
