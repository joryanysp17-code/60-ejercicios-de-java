public class MainEjercicio06 {
    public static void main(String[] args) {
        Estudiante[] grupo = {
            new Estudiante("001", "Ana", "Análisis de Software", new double[]{4.5, 4.7, 4.2, 4.8}),
            new Estudiante("002", "Luis", "Análisis de Software"),
            new Estudiante("003", "Marta", "Análisis de Software", new double[]{2.8, 3.2, 3.5, 3.0})
        };
        grupo[1].asignarNota(0, 3.8); grupo[1].asignarNota(1, 4.0);
        System.out.println("BOLETÍN ACADÉMICO");
        for (Estudiante estudiante : grupo) System.out.println(estudiante);
    }
}
