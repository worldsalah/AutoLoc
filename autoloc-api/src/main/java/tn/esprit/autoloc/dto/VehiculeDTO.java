package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;

@Schema(description = "Donnees d'entree pour creer ou modifier un vehicule")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeDTO {

    @Schema(description = "Immatriculation du vehicule", example = "198-TUN-2026", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "L'immatriculation est obligatoire")
    @Size(max = 20, message = "L'immatriculation ne doit pas depasser 20 caracteres")
    private String immatriculation;

    @Schema(description = "Marque du vehicule", example = "Toyota", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "La marque est obligatoire")
    @Size(max = 50, message = "La marque ne doit pas depasser 50 caracteres")
    private String marque;

    @Schema(description = "Modele du vehicule", example = "Yaris", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Le modele est obligatoire")
    @Size(max = 50, message = "Le modele ne doit pas depasser 50 caracteres")
    private String modele;

    @Schema(description = "Categorie du vehicule", example = "CITADINE", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La categorie est obligatoire")
    private CategorieVehicule categorie;

    @Schema(description = "Tarif journalier du vehicule", example = "120.0", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le tarif journalier est obligatoire")
    @PositiveOrZero(message = "Le tarif journalier ne peut pas etre negatif")
    private BigDecimal tarifJournalier;

    @Schema(description = "Statut du vehicule", example = "DISPONIBLE", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le statut est obligatoire")
    private StatutVehicule statut;

    @Schema(description = "Agence de rattachement", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "L'agence du vehicule est obligatoire")
    private AgenceRefDTO agence;
}
