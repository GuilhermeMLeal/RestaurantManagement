package br.com.restaurantManagement.exceptions.handlers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import br.com.restaurantManagement.exceptions.auth.ForbiddenOperationException;
import br.com.restaurantManagement.exceptions.auth.InvalidCredentialsException;
import br.com.restaurantManagement.exceptions.base.BusinessValidationException;
import br.com.restaurantManagement.exceptions.base.ResourceConflictException;
import br.com.restaurantManagement.exceptions.base.ResourceNotFoundException;

/**
 * Global exception handler responsible for intercepting application
 * exceptions and converting them into standardized HTTP error responses
 * using ProblemDetail (RFC 7807).
 *
 * <p>
 * Handles business exceptions, request validation errors,
 * database constraint violations and unexpected internal errors.
 * </p>
 *
 */
@RestControllerAdvice
public class ControllerExceptionHandler {

        private static final Logger logger = LoggerFactory.getLogger(ControllerExceptionHandler.class);

        /**
         * Handles requests for resources that do not exist.
         *
         * <p>
         * Also handles subclasses such as UserNotFoundException.
         * </p>
         *
         * @param ex the resource not found exception
         * @return a ProblemDetail with HTTP status 404 Not Found
         */
        @ExceptionHandler(ResourceNotFoundException.class)
        public ProblemDetail handleResourceNotFoundException(ResourceNotFoundException ex) {
                return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        }

        /**
         * Handles conflicts between the requested operation and the
         * current state of an existing resource.
         *
         * <p>
         * Examples include an email or login already registered
         * in the system.
         * </p>
         *
         * @param ex the resource conflict exception
         * @return a ProblemDetail with HTTP status 409 Conflict
         */
        @ExceptionHandler(ResourceConflictException.class)
        public ProblemDetail handleResourceConflictException(ResourceConflictException ex) {
                return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        }

        /**
         * Handles request parameters or path variables that cannot
         * be converted to the expected Java type.
         *
         * <p>
         * Examples include invalid UUIDs and non-numeric
         * pagination parameters.
         * </p>
         *
         * @param ex the argument type mismatch exception
         * @return a ProblemDetail with HTTP status 400 Bad Request
         */
        @ExceptionHandler(MethodArgumentTypeMismatchException.class)
        public ProblemDetail handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex) {
                return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                                "Invalid value for parameter: " + ex.getName());
        }

        /**
         * Handles request bodies that cannot be read or deserialized.
         *
         * <p>
         * Examples include malformed JSON, invalid enum values
         * and incompatible data types.
         * </p>
         *
         * @param ex the HTTP message conversion exception
         * @return a ProblemDetail with HTTP status 400 Bad Request
         */
        @ExceptionHandler(HttpMessageNotReadableException.class)
        public ProblemDetail handleHttpMessageNotReadableException(HttpMessageNotReadableException ex) {
                return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Invalid or malformed request body.");
        }

        /**
         * Handles requests that use an HTTP method not supported
         * by the requested endpoint.
         *
         * <p>
         * Preserves the HTTP headers provided by Spring,
         * including the Allow header when available.
         * </p>
         *
         * @param ex the unsupported HTTP method exception
         * @return a response entity with HTTP status 405 Method Not Allowed
         */
        @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
        public ResponseEntity<ProblemDetail> handleMethodNotSupportedException(
                        HttpRequestMethodNotSupportedException ex) {
                ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.METHOD_NOT_ALLOWED,
                                "HTTP method not allowed for this endpoint.");
                return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED).headers(ex.getHeaders()).body(problem);
        }

        /**
         * Handles violations of application business rules.
         *
         * <p>
         * Examples include invalid pagination parameters,
         * repeated passwords and updates without changes.
         * </p>
         *
         * @param ex the business validation exception
         * @return a ProblemDetail with HTTP status 400 Bad Request
         */
        @ExceptionHandler(BusinessValidationException.class)
        public ProblemDetail handleBusinessValidationException(BusinessValidationException ex) {
                return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        }

        /**
         * Handles authentication failures caused by invalid credentials.
         *
         * <p>
         * Examples include incorrect login credentials and
         * invalid current passwords during password updates.
         * </p>
         *
         * @param ex the invalid credentials exception
         * @return a ProblemDetail with HTTP status 401 Unauthorized
         */
        @ExceptionHandler(InvalidCredentialsException.class)
        public ProblemDetail handleInvalidCredentialsException(InvalidCredentialsException ex) {
                return ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, ex.getMessage());
        }

        /**
         * Handles operations that the user is not allowed to perform.
         *
         * <p>
         * Examples include unauthorized administrative operations
         * and restricted user registration.
         * </p>
         *
         * @param ex the forbidden operation exception
         * @return a ProblemDetail with HTTP status 403 Forbidden
         */
        @ExceptionHandler(ForbiddenOperationException.class)
        public ProblemDetail handleForbiddenOperationException(ForbiddenOperationException ex) {
                return ProblemDetail.forStatusAndDetail(HttpStatus.FORBIDDEN, ex.getMessage());
        }

        /**
         * Handles primary key and unique constraint violations
         * detected by the database.
         *
         * <p>
         * Provides an additional integrity safeguard when concurrent
         * requests attempt to persist duplicate records.
         * </p>
         *
         * @param ex the duplicate key exception
         * @return a ProblemDetail with HTTP status 409 Conflict
         */
        @ExceptionHandler(DuplicateKeyException.class)
        public ProblemDetail handleDuplicateKeyException(DuplicateKeyException ex) {
                return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT,
                                "A record with the provided data already exists.");
        }

        /**
         * Handles request validation failures detected by Jakarta
         * Bean Validation.
         *
         * <p>
         * Collects field validation messages and includes them
         * in the additional "errors" property of ProblemDetail.
         * </p>
         *
         * @param ex the method argument validation exception
         * @return a ProblemDetail with HTTP status 400 Bad Request
         *         containing the field validation errors
         */
        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ProblemDetail handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
                ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,
                                "One or more fields are invalid.");

                List<String> errors = ex.getBindingResult().getFieldErrors().stream()
                                .map(error -> error.getField() + ": " + error.getDefaultMessage()).toList();
                problem.setProperty("errors", errors);
                return problem;
        }

        /**
         * Handles unexpected exceptions that are not covered
         * by a more specific exception handler.
         *
         * <p>
         * Logs the exception for troubleshooting and returns
         * a generic error message to prevent internal implementation
         * details from being exposed to the client.
         * </p>
         *
         * @param ex the unexpected exception
         * @return a ProblemDetail with HTTP status 500 Internal Server Error
         */
        @ExceptionHandler(Exception.class)
        public ProblemDetail handleInternalServerError(Exception ex) {
                logger.error("Unexpected internal server error", ex);
                return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR,
                                "An unexpected error occurred.");
        }
}