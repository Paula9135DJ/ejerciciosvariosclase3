public class ejercicio2 {

    public static void main(String[] args) throws Exception {
       // forma de cálculo 1
        //var precioPorcionx100 = 5.95;
        //var precioGramo = 5.95 / 100;
        //var precioKilo = precioGramo * 1000;

        //System.out.println("Precio de 1 kg: "+ precioKilo);


        // forma de cálculo 2

        var precioPorcionx100 = 5.95;
        var precioKilo = precioPorcionx100 * 10;

        System.out.println("Precio de 1 kg: $"+ precioKilo);
        
    }

}
