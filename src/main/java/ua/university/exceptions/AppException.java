package ua.university.exceptions;

public class AppException extends Exception {
    public AppException(String message) { super(message); }
    public AppException(String message, Throwable cause) { super(message, cause); }
}


class CategoryMixException extends AppException {
    public CategoryMixException(String message) { super(message); }
}