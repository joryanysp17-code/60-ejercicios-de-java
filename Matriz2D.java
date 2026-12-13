public class Matriz2D {
    private final int[][] datos;
    public Matriz2D(int filas, int columnas) {
        if (filas <= 0 || columnas <= 0) throw new IllegalArgumentException("Filas y columnas deben ser mayores que cero.");
        datos = new int[filas][columnas];
    }
    public int getFilas() { return datos.length; }
    public int getColumnas() { return datos[0].length; }
    public void asignar(int fila, int columna, int valor) { validarPosicion(fila, columna); datos[fila][columna] = valor; }
    public int obtener(int fila, int columna) { validarPosicion(fila, columna); return datos[fila][columna]; }
    public Matriz2D sumar(Matriz2D otra) {
        if (otra == null || getFilas() != otra.getFilas() || getColumnas() != otra.getColumnas()) throw new IllegalArgumentException("Las matrices deben tener las mismas dimensiones.");
        Matriz2D resultado = new Matriz2D(getFilas(), getColumnas());
        for (int i = 0; i < getFilas(); i++) for (int j = 0; j < getColumnas(); j++) resultado.datos[i][j] = Math.addExact(datos[i][j], otra.datos[i][j]);
        return resultado;
    }
    private void validarPosicion(int fila, int columna) { if (fila < 0 || fila >= getFilas() || columna < 0 || columna >= getColumnas()) throw new IndexOutOfBoundsException("Posición fuera de la matriz."); }
    public void mostrar() { for (int[] fila : datos) { for (int valor : fila) System.out.printf("%5d", valor); System.out.println(); } }
}
