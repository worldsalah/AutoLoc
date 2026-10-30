package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Représentation d'une agence retournée par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceResponseDTO {

    @Schema(description = "Identifiant de l'agence", example = "1")
    private Long idAgence;

    @Schema(description = "Nom de l'agence", example = "Agence Tunis Centre")
    private String nom;

    @Schema(description = "Ville de l'agence", example = "Tunis")
    private String ville;

    @Schema(description = "Adresse de l'agence", example = "12 avenue Habib Bourguiba")
    private String adresse;

    @Schema(description = "Téléphone de l'agence", example = "+21671123456")
    private String telephone;
}
