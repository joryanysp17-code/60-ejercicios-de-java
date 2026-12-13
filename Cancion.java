public class Cancion {
    private final String titulo, artista;
    private final int duracionSegundos;
    public Cancion(String titulo, String artista, int duracionSegundos) {
        if (titulo == null || titulo.isBlank() || artista == null || artista.isBlank() || duracionSegundos <= 0)
            throw new IllegalArgumentException("Datos de canción inválidos.");
        this.titulo = titulo; this.artista = artista; this.duracionSegundos = duracionSegundos;
    }
    public String toString() { return titulo + " - " + artista + " (" + duracionSegundos + " s)"; }
}
