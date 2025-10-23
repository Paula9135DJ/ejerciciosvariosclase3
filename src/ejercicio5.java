public class ejercicio5 {

    public static void main(String[] args) throws Exception {
       
        double valorOrdenador = 660;
        double descuento = 0.10;
        double valorDescuento = valorOrdenador * descuento;
        double valorPagado = valorOrdenador - valorDescuento;

        System.out.println("Debo pagar en total por el ordenador y accesorios $:"+ valorPagado);

    }

}
