import java.util.Scanner;

public class ejercicio7 {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el número1: ");
        var numero1 = scanner.nextInt(); //infiere int
        scanner.nextLine();

        System.out.print("Ingrese el número2: ");
        var numero2 = scanner.nextInt(); //infiere int
        scanner.nextLine();

        var suma = numero1 + numero2;
        var resta = numero1 - numero2;
        var multiplicacion = numero1 * numero2;
        var division = numero1 / numero2;

        System.out.printf("Resultado suma: %.2f%n", suma);
        System.out.printf("Resultado resta: %.2f%n", resta);
        System.out.printf("Resultado multiplicación: %.2f%n", multiplicacion);
        System.out.printf("Resultado división: %.2f%n", division);

        scanner.close();
       
    }

}
