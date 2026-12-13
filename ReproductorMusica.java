import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class ReproductorMusica {
    private final List<Cancion> lista = new ArrayList<>();
    private int indiceActual = -1;
    private boolean reproduciendo;
    public void agregarCancion(Cancion cancion) { if (cancion == null) throw new IllegalArgumentException("Canción null."); lista.add(cancion); if (indiceActual == -1) indiceActual = 0; }
    public void reproducir() { if (lista.isEmpty()) throw new IllegalStateException("No hay canciones en la lista."); reproduciendo = true; System.out.println("Reproduciendo: " + lista.get(indiceActual)); }
    public void pausar() { if (!reproduciendo) throw new IllegalStateException("No hay una reproducción activa."); reproduciendo = false; System.out.println("Reproducción pausada."); }
    public void siguiente() { if (lista.isEmpty()) throw new IllegalStateException("No hay canciones."); indiceActual = (indiceActual + 1) % lista.size(); if (reproduciendo) System.out.println("Reproduciendo: " + lista.get(indiceActual)); }
    public void anterior() { if (lista.isEmpty()) throw new IllegalStateException("No hay canciones."); indiceActual = (indiceActual - 1 + lista.size()) % lista.size(); if (reproduciendo) System.out.println("Reproduciendo: " + lista.get(indiceActual)); }
    public List<Cancion> getLista() { return Collections.unmodifiableList(lista); }
    public boolean isReproduciendo() { return reproduciendo; }
    public void mostrarLista() { for (int i = 0; i < lista.size(); i++) System.out.println((i + 1) + ". " + lista.get(i)); }
}
