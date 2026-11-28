package br.com.fiap.menuhub.entities;

import br.com.fiap.menuhub.dtos.AddressRequestDTO;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class Address {
    private String street;
    private String streetNumber;
    private String complement;
    private String city;
    private String state;
    private String zipcode;

    Address(AddressRequestDTO addressRequestDTO) {
        this.street = addressRequestDTO.street();
        this.streetNumber = addressRequestDTO.number();
        this.complement = addressRequestDTO.complement();
        this.city = addressRequestDTO.city();
        this.state = addressRequestDTO.state();
        this.zipcode = addressRequestDTO.zipcode();
    }
}
