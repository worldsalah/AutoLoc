package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Reference a un client par son identifiant")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRefDTO {
    @Schema(description = "Identifiant du client", example = "1")
    @NotNull(message = "L'identifiant du client est obligatoire")
    private Long idClient;
}
