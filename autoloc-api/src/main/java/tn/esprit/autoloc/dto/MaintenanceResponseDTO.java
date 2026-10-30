package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Schema(description = "Representation d'une maintenance retournee par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceResponseDTO {
    @Schema(description = "Identifiant de la maintenance", example = "1")
    private Long idMaintenance;
    @Schema(description = "Date de debut", example = "2026-10-23")
    private LocalDate dateDebut;
    @Schema(description = "Date de fin", example = "2026-10-25")
    private LocalDate dateFin;
    @Schema(description = "Description de la maintenance", example = "Vidange")
    private String description;
    @Schema(description = "Vehicule concerne")
    private VehiculeResponseDTO vehicule;
}
