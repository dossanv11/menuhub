package br.com.fiap.menuhub.dtos;

import java.util.List;

public record ValidationErrorDTO(List<String> errors, int status) {
}
