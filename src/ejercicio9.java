import java.util.Scanner;

public class ejercicio9 {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese temperatura a convertir: ");
        var temperaturaCelcius = scanner.nextDouble(); //infiere int
        scanner.nextLine();

        var  fahrenheit = temperaturaCelcius * 9/5 + 32;
        var Kelvin = temperaturaCelcius + 273.15;
               
        System.out.printf("La temperatura en Fahrenheit es : %.2f%n", fahrenheit);
        System.out.printf("La temperatura en Kelvin es : %.2f%n", Kelvin);
    
        scanner.close();
    }

}
