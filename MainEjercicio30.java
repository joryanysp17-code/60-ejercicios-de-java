public class MainEjercicio30 {
    public static void main(String[] args) {
        CajaRegistradora caja = new CajaRegistradora();
        caja.agregarProducto(new ProductoVenta("Cuaderno", 5000, 2));
        caja.agregarProducto(new ProductoVenta("Lapicero", 2500, 3));
        caja.mostrarFactura();
    }
}
