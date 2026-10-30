package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Donnees d'entree pour creer ou modifier un paiement")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaiementDTO {
    @Schema(description = "Montant du paiement", example = "200.0", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le montant est obligatoire")
    @Positive(message = "Le montant doit etre positif")
    private BigDecimal montant;

    @Schema(description = "Date du paiement", example = "2026-10-23", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La date du paiement est obligatoire")
    private LocalDate datePaiement;

    @Schema(description = "Mode de paiement", example = "CARTE", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le mode de paiement est obligatoire")
    private ModePaiement modePaiement;

    @Schema(description = "Contrat associe", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le contrat est obligatoire")
    private ContratRefDTO contrat;
}
