import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class CajaRegistradora {
    private final List<ProductoVenta> productos = new ArrayList<>();
    public void agregarProducto(ProductoVenta producto) { if (producto == null) throw new IllegalArgumentException("Producto null."); productos.add(producto); }
    public long calcularTotal() { long total = 0; for (ProductoVenta p : productos) total = Math.addExact(total, p.subtotal()); return total; }
    public List<ProductoVenta> getProductos() { return Collections.unmodifiableList(productos); }
    public void mostrarFactura() { for (ProductoVenta p : productos) System.out.println(p); System.out.println("TOTAL: $" + calcularTotal()); }
}
