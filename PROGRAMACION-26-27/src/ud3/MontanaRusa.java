package ud3;

public class MontanaRusa {

    public static int contarPicos(int[] alturas) {

        int posicionAnterior;
        int posicionActual;
        int posicionSiguiente;
        int contadorPicos = 0;

        for (int i = 0; i < alturas.length; i++) {

            if (i == 0) {
                posicionAnterior = alturas[alturas.length - 1];
            } else {
                posicionAnterior = alturas[i - 1];
            }

            posicionActual = alturas[i];

            if (i == alturas.length - 1) {
                posicionSiguiente = alturas[0];
            } else {
                posicionSiguiente = alturas[i + 1];
            }

            if (posicionActual > posicionAnterior && posicionActual > posicionSiguiente) {
                contadorPicos++;
            }

        }
        return contadorPicos;
    }

    

}
