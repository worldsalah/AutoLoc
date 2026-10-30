package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Reference a une agence par son identifiant")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceRefDTO {
    @Schema(description = "Identifiant de l'agence", example = "1")
    @NotNull(message = "L'identifiant de l'agence est obligatoire")
    private Long idAgence;
}
