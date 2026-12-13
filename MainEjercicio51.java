public class MainEjercicio51 {
    public static void main(String[] args) {
        TarjetaCredito tarjeta = new TarjetaCredito("Camila", "TARJETA-DEMO-001", 1000000);
        tarjeta.realizarCompra(250000); System.out.println(tarjeta);
        tarjeta.pagar(100000); System.out.println("Después del pago: " + tarjeta);
        try { tarjeta.realizarCompra(2000000); } catch (IllegalArgumentException e) { System.out.println("Compra rechazada: " + e.getMessage()); }
    }
}
