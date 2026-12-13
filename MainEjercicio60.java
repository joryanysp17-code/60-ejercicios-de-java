public class MainEjercicio60 {
    public static void main(String[] args) {
        TermostatoInvernadero termostato = new TermostatoInvernadero(18, 22);
        System.out.println(termostato);
        termostato.setTemperaturaActual(21.5); System.out.println(termostato);
        termostato.setTemperaturaActual(23.5); System.out.println(termostato);
    }
}
