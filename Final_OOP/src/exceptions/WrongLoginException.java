package exceptions;

/**
 *
 * @author kenzyelsebaie
 */
public class WrongLoginException extends Exception {

    public WrongLoginException() {
        super();
    }

    public WrongLoginException(String s) {
        super(s);
    }
}
