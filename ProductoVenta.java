public class ProductoVenta {
    private final String nombre;
    private final long precioUnitario;
    private int cantidad;
    public ProductoVenta(String nombre, long precioUnitario, int cantidad) {
        if (nombre == null || nombre.isBlank() || precioUnitario < 0 || cantidad <= 0) throw new IllegalArgumentException("Datos del producto inválidos.");
        this.nombre = nombre; this.precioUnitario = precioUnitario; this.cantidad = cantidad;
    }
    public long subtotal() { return Math.multiplyExact(precioUnitario, cantidad); }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public String toString() { return nombre + " x" + cantidad + " = $" + subtotal(); }
}
