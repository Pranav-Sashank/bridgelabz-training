public class EarthVolume {
    public static void main(String[] args) {
        double radiusKm = 6378;
        double kmPerMile = 1.609344;
        double volumeKm = 4.0 / 3 * Math.PI * Math.pow(radiusKm, 3);
        double volumeMiles = volumeKm / Math.pow(kmPerMile, 3);
        System.out.printf("The volume of Earth in cubic kilometers is %s and in cubic miles is %s%n",
                volumeKm, volumeMiles);
    }
}
