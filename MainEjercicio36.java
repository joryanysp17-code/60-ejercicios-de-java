public class MainEjercicio36 {
    public static void main(String[] args) {
        SemaforoInteligente semaforo = new SemaforoInteligente();
        for (int i = 0; i < 6; i++) { System.out.println(semaforo); semaforo.siguienteEstado(); }
    }
}
