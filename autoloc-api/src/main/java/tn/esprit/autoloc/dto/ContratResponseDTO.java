package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Schema(description = "Representation d'un contrat retourne par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContratResponseDTO {
    @Schema(description = "Identifiant du contrat", example = "1")
    private Long idContrat;
    @Schema(description = "Date de signature", example = "2026-10-23")
    private LocalDate dateSignature;
    @Schema(description = "Montant total", example = "500.0")
    private BigDecimal montantTotal;
    @Schema(description = "Contrat valide", example = "true")
    private boolean valide;
    @Schema(description = "Reservation associee")
    private ReservationResponseDTO reservation;
    @Schema(description = "Paiements associes")
    private List<PaiementResponseDTO> paiements;
}
