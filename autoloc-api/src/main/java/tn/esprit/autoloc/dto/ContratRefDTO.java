package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Reference a un contrat par son identifiant")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratRefDTO {
    @Schema(description = "Identifiant du contrat", example = "1")
    @NotNull(message = "L'identifiant du contrat est obligatoire")
    private Long idContrat;
}
