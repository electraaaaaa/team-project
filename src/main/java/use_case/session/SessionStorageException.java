package use_case.session;

//extra exception for
public class SessionStorageException extends RuntimeException{
    public SessionStorageException(String message, Throwable cause){
        super(message, cause);
    }
}
