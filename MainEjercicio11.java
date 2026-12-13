public class MainEjercicio11 {
    public static void main(String[] args) {
        int inicio = ProcesoTransaccional.obtenerTotalProcesosCreados();
        ProcesoTransaccional p1 = new ProcesoTransaccional("Pago");
        ProcesoTransaccional p2 = new ProcesoTransaccional("Consulta");
        ProcesoTransaccional p3 = new ProcesoTransaccional("Actualización");
        System.out.println(p1); System.out.println(p2); System.out.println(p3);
        System.out.println("Objetos creados en esta prueba: " + (ProcesoTransaccional.obtenerTotalProcesosCreados() - inicio));
        System.out.println("Total global: " + ProcesoTransaccional.obtenerTotalProcesosCreados());
    }
}
