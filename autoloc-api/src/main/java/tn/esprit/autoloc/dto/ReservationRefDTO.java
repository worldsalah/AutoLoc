package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Reference a une reservation par son identifiant")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRefDTO {
    @Schema(description = "Identifiant de la reservation", example = "1")
    @NotNull(message = "L'identifiant de la reservation est obligatoire")
    private Long idReservation;
}
