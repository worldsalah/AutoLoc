package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Representation d'un equipement retourne par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipementResponseDTO {
    @Schema(description = "Identifiant de l'equipement", example = "1")
    private Long idEquipement;
    @Schema(description = "Libelle de l'equipement", example = "GPS")
    private String libelle;
}
