package ud3;

public class StringsUtil {


    public static void main(String[] args) {
        System.out.println(contarEspacios("Hola que tal estás"));
        System.out.println(invertirCadena("Hola Mundo"));
    }
    /**
     * 
     * @param cad
     * @return El número de espacios que contiene la cadena.
     */
    static int contarEspacios(String cad){
        int contadorEspacios = 0;
        for (int i = 0; i < cad.length(); i++) {
            if (cad.charAt(i) == ' ') {
                contadorEspacios++;
            }
        }
        return contadorEspacios;
    }
    /**
     * 
     * @param cad
     * @return La cadena invertida.
     */
    static String invertirCadena(String cad){
        String nuevaCadena = "";
        for (int i = cad.length() - 1 ; i > -1; i--) {
            nuevaCadena += cad.charAt(i);
        }
        cad = nuevaCadena;
        return cad;
    }

}
