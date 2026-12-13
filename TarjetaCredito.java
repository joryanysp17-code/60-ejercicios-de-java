public class TarjetaCredito {
    private final String titular;
    private final String referencia;
    private final long limiteCredito;
    private long deuda;
    public TarjetaCredito(String titular, String referencia, long limiteCredito) {
        if (titular == null || titular.isBlank() || referencia == null || referencia.isBlank() || limiteCredito <= 0)
            throw new IllegalArgumentException("Datos de tarjeta inválidos.");
        this.titular = titular; this.referencia = referencia; this.limiteCredito = limiteCredito; this.deuda = 0;
    }
    public void realizarCompra(long valor) {
        if (valor <= 0) throw new IllegalArgumentException("El valor de compra debe ser positivo.");
        if (valor > getDisponible()) throw new IllegalArgumentException("La compra supera el cupo disponible.");
        deuda = Math.addExact(deuda, valor);
    }
    public void pagar(long valor) {
        if (valor <= 0 || valor > deuda) throw new IllegalArgumentException("El pago debe ser positivo y no superar la deuda.");
        deuda -= valor;
    }
    public long getDisponible() { return limiteCredito - deuda; }
    public long getDeuda() { return deuda; }
    public String getTitular() { return titular; }
    public String toString() { return "Tarjeta de " + titular + " | Cupo: $" + limiteCredito + " | Deuda: $" + deuda + " | Disponible: $" + getDisponible(); }
}
