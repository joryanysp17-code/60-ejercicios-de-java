public class Estudiante {
    private final String codigo;
    private String nombre, carrera;
    private final double[] notas = new double[4];
    private final boolean[] registradas = new boolean[4];

    public Estudiante(String codigo, String nombre, String carrera) {
        if (codigo == null || codigo.isBlank() || nombre == null || nombre.isBlank() || carrera == null || carrera.isBlank())
            throw new IllegalArgumentException("Los datos del estudiante son obligatorios.");
        this.codigo = codigo; this.nombre = nombre; this.carrera = carrera;
    }
    public Estudiante(String codigo, String nombre, String carrera, double[] notasIniciales) {
        this(codigo, nombre, carrera);
        if (notasIniciales == null || notasIniciales.length != 4)
            throw new IllegalArgumentException("Se requiere un arreglo de exactamente cuatro notas.");
        for (int i = 0; i < 4; i++) {
            if (!Double.isFinite(notasIniciales[i]) || notasIniciales[i] < 0.0 || notasIniciales[i] > 5.0)
                throw new IllegalArgumentException("Cada nota debe estar entre 0.0 y 5.0.");
            this.notas[i] = notasIniciales[i]; this.registradas[i] = true;
        }
    }
    public void asignarNota(int posicion, double nota) {
        if (posicion < 0 || posicion >= notas.length) throw new IndexOutOfBoundsException("Posición de nota inválida.");
        if (!Double.isFinite(nota) || nota < 0.0 || nota > 5.0) throw new IllegalArgumentException("La nota debe estar entre 0.0 y 5.0.");
        notas[posicion] = nota; registradas[posicion] = true;
    }
    public double calcularPromedio() {
        double suma = 0; int cantidad = 0;
        for (int i = 0; i < notas.length; i++) if (registradas[i]) { suma += notas[i]; cantidad++; }
        return cantidad == 0 ? 0 : suma / cantidad;
    }
    public String obtenerEstado() {
        if (calcularPromedio() >= 4.5) return "Promoción";
        if (calcularPromedio() >= 3.0) return "Aprobado";
        return "Deficiente";
    }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCarrera() { return carrera; }
    public String toString() { return codigo + " | " + nombre + " | " + carrera + " | Promedio: " + String.format("%.2f", calcularPromedio()) + " | " + obtenerEstado(); }
}
