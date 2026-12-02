package ud3;

import java.util.Scanner;

public class NotasTrimestres {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int [][] notas = new int[5][3];

        //MÉTODO ALEATORIO

        int posicion;
        do {
            System.out.println("Introduce la posición del alumno del alumno : ");
            posicion = sc.nextInt();

            if (posicion < 1 || posicion > notas.length) {
                System.out.println("POSICIÓN NO VÁLIDA");
            }
        } while (posicion < 1 || posicion > notas.length);


        int sumaTrim1 = 0;
        int sumaTrim2 = 0;
        int sumaTrim3 = 0;

        for (int fila = 0; fila < notas.length; fila++) {
            sumaTrim1 += notas[fila][0];
            sumaTrim2 += notas[fila][1];
            sumaTrim3 += notas[fila][2];
        }

        double mediaPrimer = (double)sumaTrim1 / notas.length;
        double mediaSegun = (double)sumaTrim2 / notas.length;
        double mediaTercer = (double)sumaTrim3 / notas.length;

        //CÁLCULO MEDIA ALUMNO ESCOGIDO

        int sumaNotas = 0;

        for (int columna = 0; columna < notas[posicion - 1].length; columna++) {
            sumaNotas = sumaNotas + notas[posicion - 1][columna];
        }

        double mediaAlumno = (double) sumaNotas / 3;

       

        System.out.println("Media del grupo en el primer trimestre : " + mediaPrimer);
        System.out.println("Media del grupo en el segundo trimestre : " + mediaSegun);
        System.out.println("Media del grupo en el tercer trimestre : " + mediaTercer);
        System.out.println("MEDIA DEL ALUMNO : " + mediaAlumno);


        /*

        1 1 1 
        2 2 2
        3 3 3
        4 4 4
        5 5 5

        */
    }
}
