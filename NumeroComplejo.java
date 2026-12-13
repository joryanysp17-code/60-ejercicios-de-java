public final class NumeroComplejo {
    private final double real, imaginario;
    public NumeroComplejo() { this(0, 0); }
    public NumeroComplejo(double real) { this(real, 0); }
    public NumeroComplejo(double real, double imaginario) {
        if (!Double.isFinite(real) || !Double.isFinite(imaginario)) throw new IllegalArgumentException("Las partes deben ser números finitos.");
        this.real = real; this.imaginario = imaginario;
    }
    public NumeroComplejo sumar(NumeroComplejo otro) {
        validarOtro(otro); return new NumeroComplejo(real + otro.real, imaginario + otro.imaginario);
    }
    public NumeroComplejo restar(NumeroComplejo otro) {
        validarOtro(otro); return new NumeroComplejo(real - otro.real, imaginario - otro.imaginario);
    }
    public NumeroComplejo multiplicar(NumeroComplejo otro) {
        validarOtro(otro);
        return new NumeroComplejo(real * otro.real - imaginario * otro.imaginario, real * otro.imaginario + imaginario * otro.real);
    }
    public double calcularModulo() { return Math.hypot(real, imaginario); }
    private static void validarOtro(NumeroComplejo otro) { if (otro == null) throw new IllegalArgumentException("El número complejo no puede ser null."); }
    public String toString() { return String.format("%.2f %s %.2fi", real, imaginario < 0 ? "-" : "+", Math.abs(imaginario)); }
}
