package br.com.restaurantManagement.exceptions.auth;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentialsException() {
        super("Invalid login or password.");
    }

    public InvalidCredentialsException(String message) {
        super(message);
    }
}