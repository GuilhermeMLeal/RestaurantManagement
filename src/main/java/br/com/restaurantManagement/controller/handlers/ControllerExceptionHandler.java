package br.com.restaurantManagement.controller.handlers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import br.com.restaurantManagement.dtos.ErrorResponseDTO;
import br.com.restaurantManagement.dtos.ValidationErrorDTO;
import br.com.restaurantManagement.services.exceptions.ResourceNotFoundException;

// Will get the exception in runtime, by the look of the controller endpoints and will treat it
@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handlerResourceNotFoundException(ResourceNotFoundException e) {
        var status = HttpStatus.NOT_FOUND;
        return ResponseEntity.status(status.value())
                .body(new ErrorResponseDTO(status.value(), e.getMessage(),
                        "Resource not found!"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorDTO> handlerResourceNotFoundException(MethodArgumentNotValidException e) {
        var status = HttpStatus.BAD_REQUEST;
        List<String> errors = new ArrayList<>();
        for (var error : e.getBindingResult().getFieldErrors()) {
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        }
        return ResponseEntity.status(status.value()).body(new ValidationErrorDTO(errors, status.value()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> tratarErroInterno(Exception ex) {
        // Evite devolver detalhes internos da exceção ao cliente.
        var status = HttpStatus.INTERNAL_SERVER_ERROR;
        var erro = new ErrorResponseDTO(
                status.value(), "Erro interno", "Não foi possível processar a solicitação");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }

}