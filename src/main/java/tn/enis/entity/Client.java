package tn.enis.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.EqualsAndHashCode.Include;
import lombok.ToString.Exclude;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "t_client")
public class Client {

    @Id
    @Include
    private String cin;

    private String nom;
    private String prenom;

    @JsonIgnore
    @Exclude
    @OneToMany(mappedBy = "client")
    private List<Compte> comptes;
}