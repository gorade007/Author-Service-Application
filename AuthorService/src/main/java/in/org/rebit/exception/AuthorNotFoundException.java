package in.org.rebit.exception;

public class AuthorNotFoundException extends Exception {

    public AuthorNotFoundException() {
        super("Author not found");
    }
}
