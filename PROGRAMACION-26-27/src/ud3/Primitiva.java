package ud3;

import java.util.Arrays;

public class Primitiva {

    public static void main(String[] args) {

        int[] apuesta = { 1 , 5 , 9 , 10 , 89 , 100};
        int[] ganadora = {1 , 4 , 5 , 6 , 9 ,10};
       
        System.out.println(Arrays.toString(apuesta));
        System.out.println(Arrays.toString(ganadora));
        System.out.println(numAciertos(apuesta, ganadora));
    }

    static int numAciertos(int[] apuesta, int[] ganadora) {
        int contadorAciertos = 0;
        for (int i = 0; i < ganadora.length; i++) {
            int indiceValido = Arrays.binarySearch(ganadora, apuesta[i]);
            if (indiceValido > 0) {
                contadorAciertos++;
            } 
        }
        return contadorAciertos;
    }

}
