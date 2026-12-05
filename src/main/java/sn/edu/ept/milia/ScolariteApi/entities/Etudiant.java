package sn.edu.ept.milia.ScolariteApi.entities;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
public class Etudiant {
    @Schema(
            description = "identifiant de l'étudiant",
            example = "5"
    )
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    @Schema(
            description = "Le prénom de l'étudiant (obligatoire)",
            example = "Mamadou"
    )

    private String prenom;

    private String adresse;

    @Schema(
            description = "Numero de téléphone de l'étudiant ou d'un de ses parents",
            example = "+221 77 XXX XX XX"
    )
    private String telephone;

    @Enumerated(EnumType.STRING)
    private Genre genre;

    private LocalDate dateNaissance;

    private LocalDateTime dateModification;

    private Boolean isSenegalais;

    private String email;

    private String motDePasse;

    @Override
    public String toString() {
        return "id=" + id + " prenom:" + prenom + " nom:" + nom + " senegalais=" + isSenegalais + " genre=" + genre
                + " dateNaissance=" + dateNaissance + " email=" + email + " mdp=" + motDePasse;
    }
}
