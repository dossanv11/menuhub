package br.com.fiap.menuhub.dtos;

import br.com.fiap.menuhub.entities.Address;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
        "street",
        "streetNumber",
        "complement",
        "city",
        "state",
        "zipcode"
})
public record AddressResponseDTO(
        String street,
        String streetNumber,
        String complement,
        String city,
        String state,
        String zipcode
) {
    public static AddressResponseDTO fromEntity(Address address) {
        if (address == null) {
            return null;
        }
        return new AddressResponseDTO(
                address.getStreet(),
                address.getStreetNumber(),
                address.getComplement(),
                address.getCity(),
                address.getState(),
                address.getZipcode()
        );
    }
}
