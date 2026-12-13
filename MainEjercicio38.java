public class MainEjercicio38 {
    public static void main(String[] args) {
        ReproductorMusica reproductor = new ReproductorMusica();
        reproductor.agregarCancion(new Cancion("Canción A", "Artista A", 180));
        reproductor.agregarCancion(new Cancion("Canción B", "Artista B", 210));
        reproductor.mostrarLista(); reproductor.reproducir(); reproductor.siguiente(); reproductor.pausar();
        System.out.println("¿Está reproduciendo? " + reproductor.isReproduciendo());
    }
}
