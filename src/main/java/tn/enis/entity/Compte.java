package tn.enis.entity;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "t_compte")
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer rib;

    private float solde;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_client")
    private Client client;

    public Compte() {}

    public Compte(float solde, Client client) {
        this.solde = solde;
        this.client = client;
    }

    public Compte(Integer rib, float solde, Client client) {
        this.rib = rib;
        this.solde = solde;
        this.client = client;
    }

    public Integer getRib() { return rib; }
    public void setRib(Integer rib) { this.rib = rib; }
    public float getSolde() { return solde; }
    public void setSolde(float solde) { this.solde = solde; }
    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Compte compte = (Compte) o;
        return Objects.equals(rib, compte.rib);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rib);
    }

    @Override
    public String toString() {
        return "Compte{" + "rib=" + rib + ", solde=" + solde + ", client=" + client + '}';
    }
}