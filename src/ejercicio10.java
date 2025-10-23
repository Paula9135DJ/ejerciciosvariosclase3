import java.util.Scanner;

public class ejercicio10 {

    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese numero1: ");
        var numero1 = scanner.nextDouble(); //infiere int
        scanner.nextLine();

        System.out.print("Ingrese numero2: ");
        var numero2 = scanner.nextDouble(); //infiere int
        scanner.nextLine();

        System.out.print("Ingrese numero3: ");
        var numero3 = scanner.nextDouble(); //infiere int
        scanner.nextLine();

        var media = (numero1 + numero2 + numero3)/ 3;
               
        System.out.printf("La media de estos 3 numero es : %.2f%n", media);
    
        scanner.close();
    }

}
