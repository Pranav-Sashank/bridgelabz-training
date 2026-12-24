import java.util.Scanner;

public class HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double height = input.nextDouble();

        double cmPerInch = 2.54;
        int inchesPerFoot = 12;
        double totalInches = height / cmPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double inches = totalInches - feet * inchesPerFoot;
        System.out.printf("Your height in cm is %s while in feet is %s and inches is %s%n",
                height, feet, inches);
    }
}
