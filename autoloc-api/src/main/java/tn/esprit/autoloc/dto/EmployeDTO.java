package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.RoleEmploye;

@Schema(description = "Donnees d'entree pour creer ou modifier un employe")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeDTO {
    @Schema(description = "Nom de l'employe", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Le nom de l'employe est obligatoire")
    @Size(max = 50, message = "Le nom de l'employe ne doit pas depasser 50 caracteres")
    private String nom;

    @Schema(description = "Prenom de l'employe", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Le prenom de l'employe est obligatoire")
    @Size(max = 50, message = "Le prenom de l'employe ne doit pas depasser 50 caracteres")
    private String prenom;

    @Schema(description = "Role de l'employe", example = "AGENT", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Le role de l'employe est obligatoire")
    private RoleEmploye role;

    @Schema(description = "Agence de rattachement", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "L'agence de l'employe est obligatoire")
    private AgenceRefDTO agence;
}
