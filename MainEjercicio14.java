public class MainEjercicio14 {
    public static void main(String[] args) {
        NumeroComplejo a = new NumeroComplejo(2, 3);
        NumeroComplejo b = new NumeroComplejo(1, -2);
        System.out.println("A = " + a); System.out.println("B = " + b);
        System.out.println("Suma = " + a.sumar(b));
        System.out.println("Resta = " + a.restar(b));
        System.out.println("Multiplicación = " + a.multiplicar(b));
        System.out.printf("Módulo de A = %.2f%n", a.calcularModulo());
        System.out.println("A no cambia: " + a);
    }
}
