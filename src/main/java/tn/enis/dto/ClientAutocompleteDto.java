package tn.enis.dto;

public class ClientAutocompleteDto {

    private String label;  // "Nom Prénom (CIN)"
    private String value;  // identique à label
    private String cin;    // PK réelle

    public ClientAutocompleteDto() {}

    public ClientAutocompleteDto(String label, String value, String cin) {
        this.label = label;
        this.value = value;
        this.cin = cin;
    }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }
    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }
}