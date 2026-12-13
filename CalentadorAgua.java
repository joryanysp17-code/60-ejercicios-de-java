public class CalentadorAgua {
    private double temperatura;
    private boolean encendido;
    public CalentadorAgua(double temperaturaInicial) {
        if (!Double.isFinite(temperaturaInicial) || temperaturaInicial < 20 || temperaturaInicial > 75)
            throw new IllegalArgumentException("La temperatura debe estar entre 20 y 75 °C.");
        this.temperatura = temperaturaInicial; this.encendido = false;
    }
    public void setTemperatura(double temperatura) {
        if (!Double.isFinite(temperatura) || temperatura < 20 || temperatura > 75)
            throw new IllegalArgumentException("La temperatura debe estar entre 20 y 75 °C.");
        this.temperatura = temperatura;
    }
    public void encender() { encendido = true; }
    public void apagar() { encendido = false; }
    public double getTemperatura() { return temperatura; }
    public boolean isEncendido() { return encendido; }
    public String toString() { return String.format("Calentador: %.1f °C | %s", temperatura, encendido ? "ENCENDIDO" : "APAGADO"); }
}
