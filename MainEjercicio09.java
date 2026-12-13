public class MainEjercicio09 {
    public static void main(String[] args) {
        CuentaAhorroSimple cuenta = new CuentaAhorroSimple("Laura", 500000, 0.01);
        System.out.printf("Proyección a 12 meses: $%.2f%n", cuenta.simularMeses(12));
        System.out.printf("Proyección a 24 meses: $%.2f%n", cuenta.simularMeses(24));
        System.out.printf("Proyección a 36 meses: $%.2f%n", cuenta.simularMeses(36));
        cuenta.depositar(50000); cuenta.aplicarInteresMensual();
        System.out.printf("Saldo actual después de depósito e interés: $%.2f%n", cuenta.getSaldoActual());
    }
}
