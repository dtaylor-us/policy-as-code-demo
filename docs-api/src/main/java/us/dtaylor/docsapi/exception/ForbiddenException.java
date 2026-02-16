package us.dtaylor.docsapi.exception;

public class ForbiddenException extends RuntimeException {
    private final String reason;

    public ForbiddenException(String reason) {
        super("Forbidden");
        this.reason = reason;
    }

    public String reason() { return reason; }
}
