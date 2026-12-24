public class DistanceInMiles {
    public static void main(String[] args) {
        double km = 10.8;
        double kmPerMile = 1.6;
        double miles = km / kmPerMile;
        System.out.printf("The distance %s km in miles is %s%n",
                km, miles);
    }
}
