package exception;

public class NumberAboveZeroException extends RuntimeException{

    public NumberAboveZeroException() {
        super("Number above 0!");
    }

    public NumberAboveZeroException (String message) {
        super(message);
    }
}
