package ud3.ejemplos;

import java.util.Arrays;

import ud3.ArraysUtil;

public class EjemplosClaseArrays {

    public static void main(String[] args) {

        int[] numeros = ArraysUtil.arrayAleatorio(10, 1, 20);

        System.out.println("NUMEROS");
        Arrays.sort(numeros);
        System.out.println(Arrays.toString(numeros));

        System.out.println("Existe el 15 ? : " + ArraysUtil.buscar(numeros, 15));
        int posicion = Arrays.binarySearch(numeros , 15);
        System.out.println("BinarySearch (15): " + numeros);
        if (posicion < 0) {
            int indiceDeInsercion = -posicion - 1;
            System.out.println("Debería de insertarse en la posición: " + indiceDeInsercion);
        }



        /* 
        System.out.println("STRINGS");
        String[] alumnos = { "Juan A", "Matías C", "Pablo C", "David D", "Raúl E", "David E",
                "Marcos FC", "Pelayo F", "Marcos FS", "Brais G", "Fran L", "Marco L", "Maria M", "Tomas M", "Adán M",
                "Daniel M", "Diego M",
                "Lunna M", "Hendrix M", "Alexandre M", "Adrian N", "Adrian P", "Jorge P", "Martín R", "Juan S",
                "Martín S", "Aiko S", "Angel S", "Darianys V", "Yubay W", "Miguel L" };

        Arrays.sort(alumnos);
        System.out.println(Arrays.toString(alumnos));
        */
    }
}
