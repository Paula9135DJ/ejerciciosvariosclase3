import java.util.Scanner;

public class ejercicio8 {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese longitud del rectanculo: ");
        var longitud = scanner.nextDouble(); //infiere int
        scanner.nextLine();

        System.out.print("Ingrese el ancho del rectangulo: ");
        var ancho = scanner.nextDouble(); //infiere int
        scanner.nextLine();

        var area = longitud * ancho;
        var perimetro = (2*ancho) + (2*longitud);
        
        System.out.printf("El área del rectángulo es : %.2f%n", area);
        System.out.printf("El permímetro del rectángulo es : %.2f%n", perimetro);
        
        scanner.close();
    }

}
