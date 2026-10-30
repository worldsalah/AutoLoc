package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Reference a un vehicule par son identifiant")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeRefDTO {
    @Schema(description = "Identifiant du vehicule", example = "1")
    @NotNull(message = "L'identifiant du vehicule est obligatoire")
    private Long idVehicule;
}
