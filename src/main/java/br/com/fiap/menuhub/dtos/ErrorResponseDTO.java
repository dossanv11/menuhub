package br.com.fiap.menuhub.dtos;

import java.util.Map;

public record ErrorResponseDTO(
        int status,
        String error,
        String message,
        Map<String,String> errors
) {
    public ErrorResponseDTO(int status, String error, String message) {
        this(status, error, message, null);
    }
}
