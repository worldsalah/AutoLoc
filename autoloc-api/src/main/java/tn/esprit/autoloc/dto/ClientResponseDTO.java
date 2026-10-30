package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Schema(description = "Représentation d'un client retournée par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientResponseDTO {

    @Schema(description = "Identifiant du client", example = "1")
    private Long idClient;

    @Schema(description = "Nom du client", example = "Ben Salah")
    private String nom;

    @Schema(description = "Prénom du client", example = "Salah")
    private String prenom;

    @Schema(description = "Adresse e-mail du client", example = "salah.bensalah@example.com")
    private String email;

    @Schema(description = "Téléphone du client", example = "+21698123456")
    private String telephone;

    @Schema(description = "Numéro de permis de conduire", example = "12345678")
    private String numPermis;

    @Schema(description = "Date d'inscription du client", example = "2026-01-15")
    private LocalDate dateInscription;
}
