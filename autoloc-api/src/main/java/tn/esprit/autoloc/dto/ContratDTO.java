package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Schema(description = "Donnees d'entree pour creer ou modifier un contrat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratDTO {
    @Schema(description = "Date de signature", example = "2026-10-23", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La date de signature est obligatoire")
    private LocalDate dateSignature;

    @Schema(description = "Montant total", example = "500.0", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le montant total est obligatoire")
    @PositiveOrZero(message = "Le montant total ne peut pas etre negatif")
    private BigDecimal montantTotal;

    @Schema(description = "Contrat valide", example = "true")
    private boolean valide;

    @Schema(description = "Reservation associee", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La reservation du contrat est obligatoire")
    private ReservationRefDTO reservation;
}
