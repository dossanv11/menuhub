package br.com.fiap.menuhub.dtos;

import jakarta.validation.constraints.NotBlank;

public record AddressRequestDTO(

        @NotBlank(message = "Field street is required")
        String street,
        @NotBlank(message = "Field number is required")
        String number,
        @NotBlank(message = "Field complement is required")
        String complement,
        @NotBlank(message = "Field city is required")
        String city,
        @NotBlank(message = "Field state is required")
        String state,
        @NotBlank(message = "Field zipcode is required")
        String zipcode
) {
}
