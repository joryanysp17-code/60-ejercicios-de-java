public class ProcesoTransaccional {
    private static int contadorGlobalStatic = 0;
    private final int idProceso;
    private final String nombreProceso;
    public ProcesoTransaccional(String nombreProceso) {
        if (nombreProceso == null || nombreProceso.isBlank()) throw new IllegalArgumentException("El nombre del proceso es obligatorio.");
        this.idProceso = ++contadorGlobalStatic; this.nombreProceso = nombreProceso;
    }
    public static int obtenerTotalProcesosCreados() { return contadorGlobalStatic; }
    public int getIdProceso() { return idProceso; }
    public String getNombreProceso() { return nombreProceso; }
    public String toString() { return "ID: " + idProceso + " | Proceso: " + nombreProceso; }
}
