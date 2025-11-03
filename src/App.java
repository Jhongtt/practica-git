import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa tu edad: ");
        int age = scanner.nextInt();
        System.out.println("Hola, tienes " + age + " años. Bienvenido a la programación en Java.");
        scanner.close();
    }
}
