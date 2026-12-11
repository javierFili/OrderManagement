package practical.exceptions;

public class TryFlowLab {

    public static void main(String[] args) {
        flujo("ocho");
        // espero:1,2, 4 for input string: ocho , 5,6 ✅
        printl("---");
        flujo("6");
        // espero:1,2, 3 n= 6,5,6 ✅


        System.out.println(estado(4));
        // espero: finally 4 , hay 4✅

        System.out.println(estado(0));
        //espero: finally 0, agotado ✅

        printl("-----paso 3---");
        try {
            tipoEquivocado();
            // espero: antes , finally de tipoEquivocado, main: For input string: "diez" ✅
        } catch (NumberFormatException e) {
            System.out.println("main: " + e.getMessage());
        }

        printl("----paso4---");
        convertir("21");
        // espero: 42✅
        convertir("veintiuno");
        // espero: no convertible: NumberFormatException✅
        convertir(21);
        //espero: no convertible: ClassCastException✅

        printl("----Paso 5---");
        orden("A");
        orden("B");
        orden("C");
        orden("D");
        /***
         * Llamada	    espero	        real
         * orden("A")     NFE           ✅
         * orden("B")     IAE           ✅
         * orden("C")     Runtime: z    ✅
         * orden("D")     sin error     ✅
         */

    }

    private static void orden(String caso) {
        try {
            if (caso.equals("A")) Integer.parseInt("x");
            if (caso.equals("B")) throw new IllegalArgumentException("y");
            if (caso.equals("C")) throw new IllegalStateException("z");
            System.out.println("sin error");
        } catch (NumberFormatException e) {
            System.out.println("NFE");
        } catch (IllegalArgumentException e) {
            System.out.println("IAE");
        } catch (RuntimeException e) {
            System.out.println("Runtime: " + e.getMessage());
        }
    }

    private static void convertir(Object dato) {
        try {
            String s = (String) dato;
            System.out.println(Integer.parseInt(s) * 2);
        } catch (ClassCastException | NumberFormatException e) {
            System.out.println("no convertible: " + e.getClass().getSimpleName());
        }
    }

    private static void tipoEquivocado() {
        try {
            System.out.println("antes");
            Integer.parseInt("diez");
            System.out.println("después");
        } catch (ArithmeticException e) {
            System.out.println("catch aritmética");
        } finally {
            System.out.println("finally de tipoEquivocado");
        }
        System.out.println("fin de tipoEquivocado");
    }

    private static String estado(int stock) {
        try {
            if (stock == 0) {
                throw new IllegalStateException("agotado");
            }
            return "hay " + stock;
        } catch (IllegalStateException e) {
            return "catch: " + e.getMessage();
        } finally {
            System.out.println("finally " + stock);
        }
    }

    private static void flujo(String texto) {
        System.out.println("1");
        try {
            System.out.println("2");
            int n = Integer.parseInt(texto);
            System.out.println("3 n=" + n);
        } catch (NumberFormatException e) {
            System.out.println("4 " + e.getMessage());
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
/**
 * P2.1 "Si una línea del try lanza una excepción, las líneas siguientes del try tambien se saltan y el programa salta al catch si hubiera si nos va subiendo."
 * P2.2 "En el paso 2, finally 4 sale antes que hay 4 porque es un finally entonces sale antes del try aunque existe una retunr. El valor "hay 4" lo imprime el metodo que llama a estado."
 * P2.3 "En el paso 3, el finally tipoEquivocado se ejecutó, pero fin de tipoEquivocado ultimo porque la excepción lo imprime antes."
 * P2.4 "Un catch de la clase hijo debe ir antes del de la clase padre, porque si no no compila. Es la misma regla que el orden de los instanceof de la lección 04: de lo más especifoco a lo más general."
 */
