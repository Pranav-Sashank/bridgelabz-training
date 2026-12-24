import java.util.Scanner;

public class TravelComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String name = input.next();
        String fromCity = input.next();
        String viaCity = input.next();
        String toCity = input.next();
        double firstMiles = input.nextDouble();
        double secondMiles = input.nextDouble();
        int firstMinutes = input.nextInt();
        int secondMinutes = input.nextInt();

        double totalDistance = firstMiles + secondMiles;
        int totalMinutes = firstMinutes + secondMinutes;
        System.out.printf("The total distance travelled by %s from %s to %s via %s is %s miles and the total time is %s minutes%n",
                name, fromCity, toCity, viaCity, totalDistance, totalMinutes);
    }
}
