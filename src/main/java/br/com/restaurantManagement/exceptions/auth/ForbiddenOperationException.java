package br.com.restaurantManagement.exceptions.auth;

public class ForbiddenOperationException extends RuntimeException {
    public ForbiddenOperationException() {
        super("You do not have permission to perform this operation.");
    }

    public ForbiddenOperationException(String message) {
        super(message);
    }
}