public class MainEjercicio42 {
    public static void main(String[] args) {
        Matriz2D a = new Matriz2D(2, 2), b = new Matriz2D(2, 2);
        a.asignar(0, 0, 1); a.asignar(0, 1, 2); a.asignar(1, 0, 3); a.asignar(1, 1, 4);
        b.asignar(0, 0, 5); b.asignar(0, 1, 6); b.asignar(1, 0, 7); b.asignar(1, 1, 8);
        System.out.println("Matriz A:"); a.mostrar(); System.out.println("Matriz B:"); b.mostrar();
        System.out.println("Suma A + B:"); a.sumar(b).mostrar();
    }
}
