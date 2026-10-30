package tn.esprit.autoloc.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.autoloc.domain.RoleEmploye;

@Schema(description = "Representation d'un employe retourne par l'API")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeResponseDTO {
    @Schema(description = "Identifiant de l'employe", example = "1")
    private Long idEmploye;
    @Schema(description = "Nom de l'employe", example = "Dupont")
    private String nom;
    @Schema(description = "Prenom de l'employe", example = "Jean")
    private String prenom;
    @Schema(description = "Role de l'employe", example = "AGENT")
    private RoleEmploye role;
    @Schema(description = "Agence de rattachement")
    private AgenceResponseDTO agence;
}
