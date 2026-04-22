package tn.enis.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ClientAutocompleteDto {

    private String label;  // "Nom Prénom (CIN)"
    private String value;  // identique à label
    private String cin;    // PK réelle
}