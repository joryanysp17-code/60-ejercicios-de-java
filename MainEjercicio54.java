public class MainEjercicio54 {
    public static void main(String[] args) {
        CalentadorAgua calentador = new CalentadorAgua(40);
        System.out.println(calentador); calentador.encender(); System.out.println(calentador);
        calentador.setTemperatura(55); System.out.println(calentador);
        calentador.apagar(); System.out.println(calentador);
    }
}
