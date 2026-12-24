import java.util.Scanner;

public class TemperatureInFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double celsius = input.nextDouble();

        double fahrenheitResult = celsius * 9 / 5 + 32;
        System.out.printf("%s Celsius is %s Fahrenheit%n",
                celsius, fahrenheitResult);
    }
}
