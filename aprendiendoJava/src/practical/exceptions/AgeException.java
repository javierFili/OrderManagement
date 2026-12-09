package practical.exceptions;

public class AgeException extends RuntimeException {
    public AgeException(int age) {
        super("Edad no permitida:" + age);
    }
}
