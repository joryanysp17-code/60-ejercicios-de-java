public class MainEjercicio57 {
    public static void main(String[] args) {
        GeneradorContrasenas generador = new GeneradorContrasenas(14);
        System.out.println("Contraseña generada: " + generador.generar());
        generador.setLongitud(20);
        System.out.println("Contraseña de 20 caracteres: " + generador.generar());
    }
}
