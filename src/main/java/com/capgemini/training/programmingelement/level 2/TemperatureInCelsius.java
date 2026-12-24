import java.util.Scanner;

public class TemperatureInCelsius {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double fahrenheit = input.nextDouble();

        double celsiusResult = (fahrenheit - 32) * 5 / 9;
        System.out.printf("%s Fahrenheit is %s Celsius%n",
                fahrenheit, celsiusResult);
    }
}
