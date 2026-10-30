package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Donnees d'entree pour creer ou modifier un equipement")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EquipementDTO {
    @Schema(description = "Libelle de l'equipement", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Le libelle de l'equipement est obligatoire")
    @Size(max = 100, message = "Le libelle de l'equipement ne doit pas depasser 100 caracteres")
    private String libelle;
}
