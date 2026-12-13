public class RelojDigital {
    private int hora, minuto, segundo;
    private boolean modo24Horas;

    public RelojDigital() { this(0, 0, 0, true); }
    public RelojDigital(int hora, int minuto, int segundo, boolean modo24Horas) {
        if (hora < 0 || hora > 23 || minuto < 0 || minuto > 59 || segundo < 0 || segundo > 59)
            throw new IllegalArgumentException("Hora fuera de rango.");
        this.hora = hora; this.minuto = minuto; this.segundo = segundo;
        this.modo24Horas = modo24Horas;
    }
    public void avanzarSegundo() {
        segundo++;
        if (segundo == 60) { segundo = 0; minuto++; }
        if (minuto == 60) { minuto = 0; hora = (hora + 1) % 24; }
    }
    public void setModo24Horas(boolean modo) { modo24Horas = modo; }
    public String obtenerHoraFormateada() {
        if (modo24Horas) return String.format("%02d:%02d:%02d", hora, minuto, segundo);
        int hora12 = hora % 12; if (hora12 == 0) hora12 = 12;
        return String.format("%02d:%02d:%02d %s", hora12, minuto, segundo, hora < 12 ? "AM" : "PM");
    }
    public int getHora() { return hora; }
    public int getMinuto() { return minuto; }
    public int getSegundo() { return segundo; }
}
