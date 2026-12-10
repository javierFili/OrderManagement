package practical.exceptions;

public class TryFlowLab {

    public static void main(String[] args) {
        flujo("8");
        // espero:1,2, 3 n=8, 5,6 ✅
        printl("---");
        flujo("6");
        // espero:1,2, 3 n= 6,5,6 ✅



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
