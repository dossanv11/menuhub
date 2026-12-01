package br.com.fiap.menuhub.controllers.handlers;

import br.com.fiap.menuhub.dtos.ErrorResponseDTO;
import br.com.fiap.menuhub.dtos.ValidationErrorDTO;
import br.com.fiap.menuhub.exceptions.DuplicatedDataException;
import br.com.fiap.menuhub.exceptions.InvalidCredentialException;
import br.com.fiap.menuhub.exceptions.ResourceNotFoundException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestControllerAdvice
public class ControllerExceptionHandler {

    private static final Pattern DUPLICATE_KEY_FIELD_PATTERN =
            Pattern.compile("\\(([^()]+)\\)=\\(");

    @ExceptionHandler(DuplicatedDataException.class)
    public ResponseEntity<ErrorResponseDTO> handleDuplicatedDataException(DuplicatedDataException ex) {
        ErrorResponseDTO body = new ErrorResponseDTO(
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                ex.getMessage(),
                ex.getFieldErrors()
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleResourceNotFoundException(ResourceNotFoundException ex) {
        ErrorResponseDTO body = new ErrorResponseDTO(
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(InvalidCredentialException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidCredentialException(InvalidCredentialException ex) {
        ErrorResponseDTO body = new ErrorResponseDTO(
                HttpStatus.UNAUTHORIZED.value(),
                HttpStatus.UNAUTHORIZED.getReasonPhrase(),
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorDTO> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
        var status = HttpStatus.BAD_REQUEST;
        List<String> errors = new ArrayList<String>();

        for(var error : ex.getBindingResult().getFieldErrors()) {
            errors.add(error.getField() + ": " + error.getDefaultMessage());
        }

        return ResponseEntity.status(status.value()).body(new ValidationErrorDTO(errors, status.value()));
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<ErrorResponseDTO> handleDuplicateKey(DuplicateKeyException ex) {
        String rootMessage = ex.getMostSpecificCause().getMessage();

        String fieldName = extractFieldName(rootMessage);
        String friendlyMessage = fieldName != null
                ? "The value provided for '" + fieldName + "' is already in use."
                : "A record with a duplicate unique field already exists.";

        ErrorResponseDTO body = new ErrorResponseDTO(
                HttpStatus.CONFLICT.value(),
                HttpStatus.CONFLICT.getReasonPhrase(),
                friendlyMessage
        );

        return ResponseEntity.status(HttpStatus.CONFLICT).body(body);
    }

    private String extractFieldName(String message) {
        if (message == null) {
            return null;
        }
        Matcher matcher = DUPLICATE_KEY_FIELD_PATTERN.matcher(message);
        return matcher.find() ? matcher.group(1).trim() : null;
    }

}
