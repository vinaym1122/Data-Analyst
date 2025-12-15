package data.exception;

@SuppressWarnings("serial")
public class MissingColumnException extends Exception {

    public MissingColumnException(String message) {
        super(message);
    }
}
