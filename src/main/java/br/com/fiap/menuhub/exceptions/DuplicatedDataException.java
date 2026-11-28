package br.com.fiap.menuhub.exceptions;

import lombok.Getter;

import java.util.Map;

@Getter
public class DuplicatedDataException extends RuntimeException {
    private final Map<String, String> fieldErrors;

    public DuplicatedDataException(String message, Map<String, String> fieldErrors) {
        super(message);
        this.fieldErrors = fieldErrors;
    }

}
