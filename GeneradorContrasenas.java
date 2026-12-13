import java.security.SecureRandom;
public class GeneradorContrasenas {
    private int longitud;
    private final SecureRandom random = new SecureRandom();
    private static final String MAYUSCULAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String MINUSCULAS = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMEROS = "0123456789";
    private static final String SIMBOLOS = "!@#$%&*?";
    private static final String TODOS = MAYUSCULAS + MINUSCULAS + NUMEROS + SIMBOLOS;
    public GeneradorContrasenas(int longitud) {
        if (longitud < 8 || longitud > 64) throw new IllegalArgumentException("La longitud debe estar entre 8 y 64 caracteres.");
        this.longitud = longitud;
    }
    public void setLongitud(int longitud) {
        if (longitud < 8 || longitud > 64) throw new IllegalArgumentException("La longitud debe estar entre 8 y 64 caracteres.");
        this.longitud = longitud;
    }
    public String generar() {
        StringBuilder clave = new StringBuilder();
        clave.append(aleatorio(MAYUSCULAS)).append(aleatorio(MINUSCULAS)).append(aleatorio(NUMEROS)).append(aleatorio(SIMBOLOS));
        while (clave.length() < longitud) clave.append(aleatorio(TODOS));
        char[] caracteres = clave.toString().toCharArray();
        for (int i = caracteres.length - 1; i > 0; i--) { int j = random.nextInt(i + 1); char temp = caracteres[i]; caracteres[i] = caracteres[j]; caracteres[j] = temp; }
        return new String(caracteres);
    }
    private char aleatorio(String conjunto) { return conjunto.charAt(random.nextInt(conjunto.length())); }
}
