package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

@Schema(description = "Representation d'une reservation retournee par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationResponseDTO {
    @Schema(description = "Identifiant de la reservation", example = "1")
    private Long idReservation;
    @Schema(description = "Date de debut", example = "2026-10-23")
    private LocalDate dateDebut;
    @Schema(description = "Date de fin", example = "2026-10-25")
    private LocalDate dateFin;
    @Schema(description = "Statut de la reservation", example = "EN_ATTENTE")
    private StatutReservation statut;
    @Schema(description = "Client")
    private ClientResponseDTO client;
    @Schema(description = "Vehicule")
    private VehiculeResponseDTO vehicule;
    @Schema(description = "Identifiant du contrat associe", example = "1")
    private Long contratId;
}
