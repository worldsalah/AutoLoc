package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Schema(description = "Données d'entrée pour créer ou modifier une agence")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AgenceDTO {

    @Schema(description = "Nom de l'agence", example = "Agence Tunis Centre", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Le nom de l'agence est obligatoire")
    @Size(max = 100, message = "Le nom de l'agence ne doit pas dépasser 100 caractères")
    private String nom;

    @Schema(description = "Ville de l'agence", example = "Tunis", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "La ville de l'agence est obligatoire")
    @Size(max = 50, message = "La ville de l'agence ne doit pas dépasser 50 caractères")
    private String ville;

    @Schema(description = "Adresse de l'agence", example = "12 avenue Habib Bourguiba", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "L'adresse de l'agence est obligatoire")
    @Size(max = 150, message = "L'adresse de l'agence ne doit pas dépasser 150 caractères")
    private String adresse;

    @Schema(description = "Téléphone de l'agence (optionnel)", example = "+21671123456")
    @Size(max = 20, message = "Le téléphone de l'agence ne doit pas dépasser 20 caractères")
    @Pattern(regexp = "^[0-9+\\s-]*$", message = "Le téléphone de l'agence contient des caractères invalides")
    private String telephone;
}
