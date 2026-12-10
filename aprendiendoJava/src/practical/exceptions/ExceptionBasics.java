package practical.exceptions;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ExceptionBasics {
    public static void main(String[] args) {

        try {
            System.out.println("inicio");
            BigDecimal total = calcularTotal("12.50", "dos");
            System.out.println("total: " + total);
        } catch (NumberFormatException e) {
            printl("data invalido:" + e.getMessage());
        }
        // espero: 25.00
        /**
         * se imprime inicio, no nose se imprime total.
         * Pregunta	                                    Respuesta
         * tipo de excepción                            NumberFormatException
         * mensaje                                      for input string:"dos"
         * método y línea de tu código donde explotó    leercantidad.
         * qué método lo llamó, y en qué línea          lo llama el metodo calcularTotal en la linea 25
         * y a ese, quién lo llamó, y en qué línea      lo llama main
         * ¿se imprimió total: ...?                     no, no se imprime por que exploto desde la linea 8 del metodo main.
         */
        // T1, paso3
        /**
         * no exploto, en el metodo calcularTotal qu es otro metodo, es la misma exception pero diferente mesaje: Character, si neither a decimal digit number, decimal point, nor "e" notation exponetial mark.
         */
        //T1, paso 4
        /**
         * sale 25.00
         */
        //T2, pasp 5
        /**
         * no sale total por que saltamos al catch por lo tanto solo se imprimi el dato invalido....
         */
        printl("----Parte B---");
        // cargar();
        // no compila: Unhandled exception: java.lang.Exception

        /**
         * Caso	Código	¿compila?                                                                   espero	real	error (si no compila)
         * A	throw new IllegalStateException("cerrado");                                         cerraoo
         * B	throw new Exception("cerrado");                                                     no compila
         * C	un método static void cargar() throws Exception { ... } llamado desde main sin try  no compila
         * D	Files.readString(Path.of("data/nada.txt"));                                         no compila
         * E	Integer.parseInt("abc");                                                            no compila
         * F	Thread.sleep(100);                                                                  no compila
         * G	try { System.out.println("hola"); } catch (IOException e) { }                       no compila
         */
        printl("----Parte c---");
        try {
            List.of("S", "M").add("L");
        } catch (UnsupportedOperationException e) {
            printl(e.getMessage(), e.getClass().getSimpleName());
            // espero: UnsupportedOperationException
        }
        try {
            new ArrayList<>(List.of("S", "M")).get(5);
        } catch (IndexOutOfBoundsException e) {
            printl(e.getMessage(), e);
            // espero: IndexOutOfBoundsException
        }
    }

    private static void caseA() {
        throw new IllegalStateException("cerrado");
    }

    private static void caseB() {
        // throw new Exception("cerrado");
        // no compila: Unhandled exception: java.lang.Exception
    }

    private static void cargar() throws Exception {

    }

    private static void caseD() {
        // Files.readString(Path.of("data/nada.txt"));
        // no compila: Unhandled exception: java.io.IOException
    }

    private static void caseE() {
        Integer.parseInt("abc");
    }

    private static void caseF() {
        // Thread.sleep(100);
        // no compila:Unhandled exception: java.lang.InterruptedException
    }

    private static void caseEG() {
//        try {
//            System.out.println("hola");
//        } catch (IOException e) {
//        }
        // no compila: Exception 'java.io.IOException' is never thrown in the corresponding try block
    }

    static BigDecimal calcularTotal(String precio, String cantidad) {
        BigDecimal p = new BigDecimal(precio);
        int c = leerCantidad(cantidad);
        return p.multiply(BigDecimal.valueOf(c));
    }

    static int leerCantidad(String texto) {
        return Integer.parseInt(texto);
    }

    public static void printl(Object... o) {
        for (Object item : o) {
            System.out.println(item);
        }
    }
}
/**
 * P1.1 "En un stack trace, la primera línea dice la exception y el mensaje. Después busco la primera línea at que tenga funciones echas por mi, porque ahí esta el metodo donde exploto."
 * P1.2 "Una excepción es checked si hereda de RuntimeExceptio pero no de Exception. El compilador me obliga a usar un try catch o a  declararlo en el metodo."
 * P1.3 "En el paso 7, getMessage() imprimió UnsupportedOperationException porque era una exception. Para depurar es mejor imprimir el error y la causa."
 * P1.4 "El caso E compila aunque falla al ejecutar porque NumberFormatException es texto no enteros."
 */
