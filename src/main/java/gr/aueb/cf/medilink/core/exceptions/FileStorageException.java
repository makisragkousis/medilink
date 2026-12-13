package gr.aueb.cf.medilink.core.exceptions;

public class FileStorageException extends AppGenericException{
    private static final String CODE_DEFAULT = "FileStorageError";

    public FileStorageException(String code, String message) {
        super(code + CODE_DEFAULT, message);
    }
}
