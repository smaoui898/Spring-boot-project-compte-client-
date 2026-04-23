package tn.enis.entity;

import java.util.List;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "t_client")
public class Client {

    @Id
    private String cin;
    private String nom;
    private String prenom;

    @JsonIgnore
    @OneToMany(mappedBy = "client")
    private List<Compte> comptes;

    public Client() {}

    public Client(String cin, String nom, String prenom) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
    }

    public Client(String cin, String nom, String prenom, List<Compte> comptes) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.comptes = comptes;
    }

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public List<Compte> getComptes() { return comptes; }
    public void setComptes(List<Compte> comptes) { this.comptes = comptes; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Client client = (Client) o;
        return Objects.equals(cin, client.cin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cin);
    }

    @Override
    public String toString() {
        return "Client{" + "cin='" + cin + '\'' + ", nom='" + nom + '\'' + ", prenom='" + prenom + '\'' + '}';
    }
}