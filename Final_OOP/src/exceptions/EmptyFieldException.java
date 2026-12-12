package exceptions;

/**
 *
 * @author kenzyelsebaie
 */
public class EmptyFieldException extends Exception {

    public EmptyFieldException() {
        super();
    }

    public EmptyFieldException(String s) {
        super(s);
    }
}
