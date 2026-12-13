public class CuentaAhorroSimple {
    private final String titular;
    private double saldoActual;
    private final double tasaInteresMensual;
    public CuentaAhorroSimple(String titular, double saldoInicial, double tasaInteresMensual) {
        if (titular == null || titular.isBlank()) throw new IllegalArgumentException("El titular es obligatorio.");
        if (!Double.isFinite(saldoInicial) || saldoInicial <= 0) throw new IllegalArgumentException("El saldo inicial debe ser positivo.");
        if (!Double.isFinite(tasaInteresMensual) || tasaInteresMensual < 0 || tasaInteresMensual > 1)
            throw new IllegalArgumentException("La tasa mensual debe estar entre 0 y 1 (0% a 100%).");
        this.titular = titular; this.saldoActual = saldoInicial; this.tasaInteresMensual = tasaInteresMensual;
    }
    public void aplicarInteresMensual() { saldoActual *= (1 + tasaInteresMensual); }
    public double simularMeses(int numeroMeses) {
        if (numeroMeses <= 0) throw new IllegalArgumentException("El número de meses debe ser mayor que cero.");
        double saldoFuturo = saldoActual;
        for (int i = 0; i < numeroMeses; i++) saldoFuturo *= (1 + tasaInteresMensual);
        return saldoFuturo;
    }
    public void depositar(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) throw new IllegalArgumentException("El depósito debe ser positivo.");
        saldoActual += valor;
    }
    public void retirar(double valor) {
        if (!Double.isFinite(valor) || valor <= 0 || valor > saldoActual) throw new IllegalArgumentException("Retiro inválido o saldo insuficiente.");
        saldoActual -= valor;
    }
    public String getTitular() { return titular; }
    public double getSaldoActual() { return saldoActual; }
}
