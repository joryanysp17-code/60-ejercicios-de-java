public class MainEjercicio23 {
    public static void main(String[] args) {
        DadoElectronico dado1 = new DadoElectronico(6);
        DadoElectronico dado2 = new DadoElectronico(6);
        int suma = DadoElectronico.lanzarDosDados(dado1, dado2);
        System.out.println(dado1); System.out.println(dado2);
        System.out.println("Suma de los resultados: " + suma);
    }
}
