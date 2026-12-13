public class MainEjercicio27 {
    public static void main(String[] args) {
        Fraccion a = new Fraccion(1, 2), b = new Fraccion(1, 3);
        System.out.println("Suma: " + a.sumar(b));
        System.out.println("Resta: " + a.restar(b));
        System.out.println("Multiplicación: " + a.multiplicar(b));
        System.out.println("División: " + a.dividir(b));
        System.out.println("Suma con entero: " + a.sumar(2));
    }
}
