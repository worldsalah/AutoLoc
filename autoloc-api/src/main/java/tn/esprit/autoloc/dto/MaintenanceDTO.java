package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Schema(description = "Donnees d'entree pour creer ou modifier une maintenance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MaintenanceDTO {
    @Schema(description = "Date de debut", example = "2026-10-23", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La date de debut est obligatoire")
    private LocalDate dateDebut;

    @Schema(description = "Date de fin", example = "2026-10-25")
    private LocalDate dateFin;

    @Schema(description = "Description de la maintenance", example = "Vidange")
    @Size(max = 255, message = "La description ne doit pas depasser 255 caracteres")
    private String description;

    @Schema(description = "Vehicule concerne", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le vehicule est obligatoire")
    private VehiculeRefDTO vehicule;
}
