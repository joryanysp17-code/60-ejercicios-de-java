public class SemaforoInteligente {
    public enum Estado { ROJO, VERDE, AMARILLO }
    private Estado estado;
    public SemaforoInteligente() { this(Estado.ROJO); }
    public SemaforoInteligente(Estado estadoInicial) { if (estadoInicial == null) throw new IllegalArgumentException("Estado inicial inválido."); estado = estadoInicial; }
    public void siguienteEstado() {
        switch (estado) { case ROJO -> estado = Estado.VERDE; case VERDE -> estado = Estado.AMARILLO; case AMARILLO -> estado = Estado.ROJO; }
    }
    public Estado getEstado() { return estado; }
    public String toString() { return "Semáforo: " + estado; }
}
