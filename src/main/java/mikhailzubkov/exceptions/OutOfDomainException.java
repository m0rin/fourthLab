package mikhailzubkov.exceptions;

public class OutOfDomainException extends IllegalArgumentException {
    public OutOfDomainException(String message) {
        super(message);
    }
}
