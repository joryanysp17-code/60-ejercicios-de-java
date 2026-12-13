public class MainEjercicio02 {
    public static void main(String[] args) {
        RelojDigital reloj = new RelojDigital(23, 59, 59, true);
        System.out.println("Antes: " + reloj.obtenerHoraFormateada());
        reloj.avanzarSegundo();
        System.out.println("Después: " + reloj.obtenerHoraFormateada());
        reloj.setModo24Horas(false);
        System.out.println("Formato 12 horas: " + reloj.obtenerHoraFormateada());
    }
}
