public final class Fraccion {
    private final long numerador, denominador;
    public Fraccion(long numerador, long denominador) {
        if (denominador == 0) throw new IllegalArgumentException("El denominador no puede ser cero.");
        if (denominador == Long.MIN_VALUE || (denominador < 0 && numerador == Long.MIN_VALUE)) throw new ArithmeticException("Valor demasiado grande.");
        if (denominador < 0) { numerador = -numerador; denominador = -denominador; }
        long divisor = mcd(absSeguro(numerador), denominador);
        this.numerador = numerador / divisor; this.denominador = denominador / divisor;
    }
    private static long absSeguro(long n) { if (n == Long.MIN_VALUE) throw new ArithmeticException("Valor demasiado grande."); return Math.abs(n); }
    private static long mcd(long a, long b) { while (b != 0) { long t = b; b = a % b; a = t; } return a == 0 ? 1 : a; }
    public Fraccion sumar(Fraccion otra) { validar(otra); return new Fraccion(Math.addExact(Math.multiplyExact(numerador, otra.denominador), Math.multiplyExact(otra.numerador, denominador)), Math.multiplyExact(denominador, otra.denominador)); }
    public Fraccion sumar(long entero) { return sumar(new Fraccion(entero, 1)); }
    public Fraccion restar(Fraccion otra) { validar(otra); return new Fraccion(Math.subtractExact(Math.multiplyExact(numerador, otra.denominador), Math.multiplyExact(otra.numerador, denominador)), Math.multiplyExact(denominador, otra.denominador)); }
    public Fraccion multiplicar(Fraccion otra) { validar(otra); return new Fraccion(Math.multiplyExact(numerador, otra.numerador), Math.multiplyExact(denominador, otra.denominador)); }
    public Fraccion dividir(Fraccion otra) { validar(otra); if (otra.numerador == 0) throw new ArithmeticException("No se puede dividir por cero."); return new Fraccion(Math.multiplyExact(numerador, otra.denominador), Math.multiplyExact(denominador, otra.numerador)); }
    private static void validar(Fraccion f) { if (f == null) throw new IllegalArgumentException("La fracción no puede ser null."); }
    public String toString() { return numerador + "/" + denominador; }
}
