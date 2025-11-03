import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Temperature in Fahrenheit: ");
        double fahrenheit = scanner.nextDouble();
        double celsius;
        
        // Convert Fahrenheit to Celsius
        celsius = (fahrenheit - 32) * 5.0 / 9.0;

        System.out.printf("%.1f°F is equal to %.1f°C%n", fahrenheit, celsius);
        scanner.close();
    }
}
