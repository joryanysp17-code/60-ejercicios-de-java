public class PedidoCafe {
    private final String producto;
    private final long precioUnitario;
    private int cantidad;
    public PedidoCafe(String producto, long precioUnitario) { this(producto, precioUnitario, 1); }
    public PedidoCafe(String producto, long precioUnitario, int cantidad) {
        if (producto == null || producto.isBlank() || precioUnitario <= 0 || cantidad <= 0) throw new IllegalArgumentException("Datos del pedido inválidos.");
        this.producto = producto; this.precioUnitario = precioUnitario; this.cantidad = cantidad;
    }
    public void cambiarCantidad(int cantidad) { if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser positiva."); this.cantidad = cantidad; }
    public long calcularTotal() { return Math.multiplyExact(precioUnitario, cantidad); }
    public String toString() { return producto + " x" + cantidad + " = $" + calcularTotal(); }
}
