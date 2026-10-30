package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;

@Schema(description = "Representation d'un paiement retourne par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaiementResponseDTO {
    @Schema(description = "Identifiant du paiement", example = "1")
    private Long idPaiement;
    @Schema(description = "Montant du paiement", example = "200.0")
    private BigDecimal montant;
    @Schema(description = "Date du paiement", example = "2026-10-23")
    private LocalDate datePaiement;
    @Schema(description = "Mode de paiement", example = "CARTE")
    private ModePaiement modePaiement;
    @Schema(description = "Identifiant du contrat associe", example = "1")
    private Long contratId;
}
