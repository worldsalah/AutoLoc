package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Schema(description = "Données d'entrée pour créer ou modifier un client")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDTO {

    @Schema(description = "Nom du client", example = "Ben Salah", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Le nom du client est obligatoire")
    @Size(max = 50, message = "Le nom du client ne doit pas dépasser 50 caractères")
    private String nom;

    @Schema(description = "Prénom du client", example = "Salah", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Le prénom du client est obligatoire")
    @Size(max = 50, message = "Le prénom du client ne doit pas dépasser 50 caractères")
    private String prenom;

    @Schema(description = "Adresse e-mail du client", example = "salah.bensalah@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "L'e-mail du client est obligatoire")
    @Email(message = "L'e-mail du client n'est pas valide")
    @Size(max = 100, message = "L'e-mail du client ne doit pas dépasser 100 caractères")
    private String email;

    @Schema(description = "Téléphone du client (optionnel)", example = "+21698123456")
    @Size(max = 20, message = "Le téléphone du client ne doit pas dépasser 20 caractères")
    @Pattern(regexp = "^[0-9+\\s-]*$", message = "Le téléphone du client contient des caractères invalides")
    private String telephone;

    @Schema(description = "Numéro de permis de conduire", example = "12345678", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Le numéro de permis est obligatoire")
    @Size(max = 30, message = "Le numéro de permis ne doit pas dépasser 30 caractères")
    private String numPermis;

    @Schema(description = "Date d'inscription du client", example = "2026-01-15", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La date d'inscription est obligatoire")
    @PastOrPresent(message = "La date d'inscription ne peut pas être dans le futur")
    private LocalDate dateInscription;
}
