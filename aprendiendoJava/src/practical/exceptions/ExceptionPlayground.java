package practical.exceptions;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

class Lampara implements AutoCloseable {
    private final String nombre;

    public Lampara(String nombre) {
        this.nombre = nombre;
        System.out.println("enciendo " + nombre);
    }

    public void usar() {
        System.out.println("uso " + nombre);
    }

    public void romper() {
        throw new IllegalStateException(nombre + " se rompió");
    }

    @Override
    public void close() {
        System.out.println("apago " + nombre);
    }
}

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
        printl(dividirSeguro(10, 0));
        // espero: 0
        printl(dividirSeguro(0, 10));
        // espero: 0
        /**
         * no se puede identificar cual de estos fallo, por lo tanto no se podra determinaar, bueno se
         * que fallo el primero, pero cuando existen cosas mas complicadas que estas nose sabe que fallo o donde exactamente.
         */

        printl("5. Excepciones propias del dominio");
        try {
            entrarAlCasino(16);
        } catch (AgeException e) {
            printl(e.getMessage());
        }

        printl("6. try-with-resources: cerrar lo que abres");

        printl("7. Fechas con java.time");
        LocalDate cumple = LocalDate.of(2026, 10, 31);
        cumple.plusMonths(1);
        printl(cumple);
        // espero: 2026-10-31
        printl(ChronoUnit.DAYS.between(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 25)));
        // espero: 24
        printl(Period.between(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 25)));
        // espero:0-0-24

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        printl(LocalDate.of(2026, 7, 9).format(formatter));
        printl(LocalDate.parse("24/12/2026", formatter));


    }

    private static void entrarAlCasino(int age) {
        if (age < 18) {
            throw new AgeException(age);
        }
    }

    private static int dividirSeguro(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            return 0;
        }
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
/**
 * diferencia entre throw y throws: es que uno es diferecto el sin s y el otros avisa que puede tenre una excepcion y que el que lo esta llamando debe gestionarlo.
 * Inventory.reserve,no, no deberia tragarse la excepcion, deberia informar exactamente lo que paso.
 * findByName("teclado"), mejor optional ya que ese metodo es una llamada la BD que es posible que no tenga o no se encuentre.
 */

/**
 * de que clase hereda una excepcion de negocio y por que?: Hereda de runTimeException, es que es la clase padre de la excepciones.
 * que paso con getMessage() si el constructor no llama a super(mensaje)?: pues queda como null ya que no se escribio el mensaje en la clase padre.
 * por que en bet el subtract va al final? por que p[rimero se hacen las validaciones iniciales luego las validaciones a las  regas de negocio.
 */

/**
 * que tiene que implementar una clase para usarse en try?: autoclseable, el motodo close();
 * Abres a y despues b en el mismo try, en que orden se cierran?: en orden inverso es decir b y luego a
 * hay una excepcion dentro del try, que se ejecuta primero: el close o el cath?:  el close(), despues del catch y al final el finally.
 */

/**
 * ¿Qué imprime LocalDate d = LocalDate.of(2026, 1, 1); d.plusDays(10); System.out.println(d);?
 * no se guardo.
 * ¿Cuánto es LocalDate.of(2027, 1, 31).plusMonths(1)?
 * 2027-02-28
 * ¿Por qué no se escribe LocalDate.now() dentro de un método de dominio?
 * por que no se podria probar el metodo.
 * Period.between(1 de mayo, 15 de julio).getDays() da 14. ¿Por qué no 75?
 * por uqe solo estamos preguntardos por los dias que falta, no por los meses, anios
 */

/**
 * Respuesta a las preguntas.
 * Una excepción ocurre en leerCantidad, llamado por procesar, llamado por main, y nadie la atrapa. ¿Qué métodos terminan? ¿Qué línea del stack trace miras primero?
 * R: terminan leerCantidad, main hasta el final de runtimeexceptioon, se ve primero el error
 * Diferencia entre checked y unchecked: ¿quién es el padre de cada una? ¿qué te obliga a hacer el compilador?
 * R: El checked tiene como padre a Exception mientras que unchecked de runtimeException, cuando es checked el compiladorme obliga a gestionarlo, mientras que unchecked el compilador no reclama y es libre para que sea gestionado o no, es decir que se puede propagar.
 * ¿Qué imprime un try que hace return "x" y tiene un finally que imprime "F"? ¿En qué orden?
 * R: imprime x y luego F en el orde x-->F
 * ¿Por qué no compila catch (RuntimeException e) antes de catch (NumberFormatException e)? ¿Qué regla de la lección 04 es la misma?
 * R: noes
 * ¿Qué tiene de malo catch (Exception e) { return false; }? ¿Qué harías en su lugar?
 * R: por que silenciamos el error,  se podria personalizar una exception o usar una existente.
 * Escribe (de memoria) el esqueleto de una excepción propia con un mensaje: ¿de qué clase hereda? ¿qué llamas en el constructor para que getMessage() no sea null?
 * R: public class LimitBetException extends RuntimeExceptino { public LimitBetException(Bet bet){super(...)}...},  llamo a su padre mediante super();
 * ¿Para qué sirve el segundo parámetro de super(message, cause)? ¿Qué aparece en el stack trace?
 * R: sirve para poder usar e.getCause(),  nos avisa el por que, bueno lo tenemos que poner nosotros.
 * En un try-with-resources con dos recursos y una excepción en el cuerpo: ¿en qué orden se cierran? ¿Se cierran antes o después del catch?
 * R: en el orden inverso a lo que se abrieron, se cierran antes.
 * LocalDate d = LocalDate.of(2027, 1, 31); d.plusMonths(1); ¿Cuánto vale d? ¿Y cuánto valdría si guardaras el resultado?
 * R: da el mismo que al inicio, seria el mismo.
 * ¿Por qué Renewal debería recibir LocalDate today en vez de llamar a LocalDate.now()? ¿Qué problema evita?
 * R: por que asi podriamos testear el metodo.
 */