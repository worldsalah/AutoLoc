package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;

import java.math.BigDecimal;

@Schema(description = "Representation d'un vehicule retourne par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VehiculeResponseDTO {

    @Schema(description = "Identifiant du vehicule", example = "1")
    private Long idVehicule;

    @Schema(description = "Immatriculation du vehicule", example = "198-TUN-2026")
    private String immatriculation;

    @Schema(description = "Marque du vehicule", example = "Toyota")
    private String marque;

    @Schema(description = "Modele du vehicule", example = "Yaris")
    private String modele;

    @Schema(description = "Categorie du vehicule", example = "CITADINE")
    private CategorieVehicule categorie;

    @Schema(description = "Tarif journalier du vehicule", example = "120.0")
    private BigDecimal tarifJournalier;

    @Schema(description = "Statut du vehicule", example = "DISPONIBLE")
    private StatutVehicule statut;

    @Schema(description = "Agence de rattachement")
    private AgenceResponseDTO agence;
}
