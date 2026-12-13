public class MainEjercicio47 {
    public static void main(String[] args) {
        PedidoCafe pedidoIndividual = new PedidoCafe("Café americano", 4000);
        PedidoCafe pedidoGrupal = new PedidoCafe("Capuchino", 6500, 3);
        System.out.println(pedidoIndividual); System.out.println(pedidoGrupal);
        pedidoGrupal.cambiarCantidad(4);
        System.out.println("Pedido actualizado: " + pedidoGrupal);
    }
}
