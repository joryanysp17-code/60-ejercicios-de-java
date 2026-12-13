import java.util.Random;
public class DadoElectronico {
    private final int caras;
    private int resultado;
    private final Random aleatorio = new Random();
    public DadoElectronico(int caras) {
        if (caras < 2) throw new IllegalArgumentException("Un dado debe tener al menos dos caras.");
        this.caras = caras;
    }
    public int lanzar() { resultado = aleatorio.nextInt(caras) + 1; return resultado; }
    public static int lanzarDosDados(DadoElectronico primero, DadoElectronico segundo) {
        if (primero == null || segundo == null) throw new IllegalArgumentException("Los dados no pueden ser null.");
        return primero.lanzar() + segundo.lanzar();
    }
    public int getResultado() { return resultado; }
    public String toString() { return "Dado de " + caras + " caras: " + (resultado == 0 ? "sin lanzar" : resultado); }
}
