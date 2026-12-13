public class TermostatoInvernadero {
    private double temperaturaActual, temperaturaObjetivo;
    private boolean calefaccionEncendida;
    public TermostatoInvernadero(double temperaturaActual, double temperaturaObjetivo) {
        validarActual(temperaturaActual); validarObjetivo(temperaturaObjetivo);
        this.temperaturaActual = temperaturaActual; this.temperaturaObjetivo = temperaturaObjetivo; actualizarEstado();
    }
    public void setTemperaturaActual(double temperatura) { validarActual(temperatura); temperaturaActual = temperatura; actualizarEstado(); }
    public void setTemperaturaObjetivo(double temperatura) { validarObjetivo(temperatura); temperaturaObjetivo = temperatura; actualizarEstado(); }
    private void validarActual(double t) { if (!Double.isFinite(t) || t < -20 || t > 60) throw new IllegalArgumentException("Temperatura actual fuera de -20 a 60 °C."); }
    private void validarObjetivo(double t) { if (!Double.isFinite(t) || t < 0 || t > 40) throw new IllegalArgumentException("Temperatura objetivo fuera de 0 a 40 °C."); }
    private void actualizarEstado() {
        if (!calefaccionEncendida && temperaturaActual < temperaturaObjetivo - 1) calefaccionEncendida = true;
        else if (calefaccionEncendida && temperaturaActual >= temperaturaObjetivo + 1) calefaccionEncendida = false;
    }
    public boolean isCalefaccionEncendida() { return calefaccionEncendida; }
    public String toString() { return String.format("Actual: %.1f °C | Objetivo: %.1f °C | Calefacción: %s", temperaturaActual, temperaturaObjetivo, calefaccionEncendida ? "ENCENDIDA" : "APAGADA"); }
}
