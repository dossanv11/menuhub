package br.com.fiap.menuhub.controllers.handlers;

import br.com.fiap.menuhub.exceptions.DuplicatedDataException;
import br.com.fiap.menuhub.exceptions.InvalidCredentialException;
import br.com.fiap.menuhub.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@RestControllerAdvice
public class ControllerExceptionHandler {

    private static final Pattern DUPLICATE_KEY_FIELD_PATTERN =
            Pattern.compile("\\(([^()]+)\\)=\\(");

    @ExceptionHandler(DuplicatedDataException.class)
    public ResponseEntity<ProblemDetail> handleDuplicatedDataException(
            DuplicatedDataException ex,
            HttpServletRequest request
    ) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
        problem.setTitle(HttpStatus.CONFLICT.getReasonPhrase());
        problem.setType(URI.create("about:blank"));
        problem.setInstance(URI.create(request.getRequestURI()));

        if (ex.getFieldErrors() != null) {
            problem.setProperty("fieldErrors", ex.getFieldErrors());
        }

        return ResponseEntity.status(HttpStatus.CONFLICT).body(problem);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleResourceNotFoundException(
            ResourceNotFoundException ex,
            HttpServletRequest request
    ) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problem.setTitle(HttpStatus.NOT_FOUND.getReasonPhrase());
        problem.setType(URI.create("about:blank"));
        problem.setInstance(URI.create(request.getRequestURI()));

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(problem);
    }

    @ExceptionHandler(InvalidCredentialException.class)
    public ResponseEntity<ProblemDetail> handleInvalidCredentialException(
            InvalidCredentialException ex,
            HttpServletRequest request
    ) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, ex.getMessage());
        problem.setTitle(HttpStatus.UNAUTHORIZED.getReasonPhrase());
        problem.setType(URI.create("about:blank"));
        problem.setInstance(URI.create(request.getRequestURI()));

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(problem);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request
    ) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Validation failed for one or more fields."
        );
        problem.setTitle(HttpStatus.BAD_REQUEST.getReasonPhrase());
        problem.setType(URI.create("about:blank"));
        problem.setInstance(URI.create(request.getRequestURI()));
        problem.setProperty("errors", errors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problem);
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<ProblemDetail> handleDuplicateKey(
            DuplicateKeyException ex,
            HttpServletRequest request
    ) {
        String rootMessage = ex.getMostSpecificCause().getMessage();
        String fieldName = extractFieldName(rootMessage);

        String friendlyMessage = fieldName != null
                ? "The value provided for '" + fieldName + "' is already in use."
                : "A record with a duplicate unique field already exists.";

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, friendlyMessage);
        problem.setTitle(HttpStatus.CONFLICT.getReasonPhrase());
        problem.setType(URI.create("about:blank"));
        problem.setInstance(URI.create(request.getRequestURI()));

        return ResponseEntity.status(HttpStatus.CONFLICT).body(problem);
    }

    private String extractFieldName(String message) {
        if (message == null) {
            return null;
        }
        Matcher matcher = DUPLICATE_KEY_FIELD_PATTERN.matcher(message);
        return matcher.find() ? matcher.group(1).trim() : null;
    }
}
