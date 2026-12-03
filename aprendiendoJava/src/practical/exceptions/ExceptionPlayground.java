package practical.exceptions;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExceptionPlayground {
    public static void main(String[] args) {
        //registrar("treinta");
        // respuesta: Exception in thread "main" java.lang.NumberFormatException: For input string: "treinta"
        //registrar("B");
        // respuesta: Exception in thread "main" java.lang.NumberFormatException: For input string: "B"
        //printl("----3 try,catch,finally");

        pagar("15.90");
        // espero: 1 /n 2 /n 3 15.90 /n 5 /n 6
        pagar("15,90");
        //espero: 4 5 6

        printl("4. throw vs throws, y ¿atrapar o dejar pasar?");
    }

    private static int edad(String texto) {
        return Integer.parseInt(texto);
    }

    private static void registrar(String texto) {
        printl(edad(texto));
    }

    private static void prueba2() {
        // throw new IllegalStateException("caja cerrada");
        //throw new Exception("caja cerrada");
        //no compila: Unhandled exception: java.lang.Exception
        //Integer res = Integer.parseInt("cien");
        // si compila
        //Files.readString(Path.of("x.txt"));
        //no compila: Unhandled exception: java.io.IOException
        // Thread.sleep(100);
        // no compila: Unhandled exception: java.lang.InterruptedException
    }

    private static void pagar(String monto) {
        System.out.println("1");
        try {
            System.out.println("2");
            BigDecimal m = new BigDecimal(monto);
            System.out.println("3 " + m);
        } catch (NumberFormatException e) {
            System.out.println("4");
        } finally {
            System.out.println("5");
        }
        System.out.println("6");
    }

    public static void printl(Object... o) {
        for (Object item : o) {
            System.out.println(item);
        }
    }
}
