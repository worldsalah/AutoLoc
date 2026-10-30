package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.StatutReservation;

import java.time.LocalDate;

@Schema(description = "Donnees d'entree pour creer ou modifier une reservation")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    @Schema(description = "Date de debut", example = "2026-10-23", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La date de debut est obligatoire")
    private LocalDate dateDebut;

    @Schema(description = "Date de fin", example = "2026-10-25", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La date de fin est obligatoire")
    private LocalDate dateFin;

    @Schema(description = "Statut de la reservation", example = "EN_ATTENTE", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le statut de la reservation est obligatoire")
    private StatutReservation statut;

    @Schema(description = "Client", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le client est obligatoire")
    private ClientRefDTO client;

    @Schema(description = "Vehicule", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le vehicule est obligatoire")
    private VehiculeRefDTO vehicule;
}
