package tn.esprit.autoloc.web.controller;

import java.util.List;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;
import tn.esprit.autoloc.service.IAgenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@Tag(name = "Agences", description = "API de gestion des agences")
@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
public class AgenceController {

    private final IAgenceService agenceService;

    @Operation(summary = "Lister toutes les agences")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Liste retournee avec succes")})
    @GetMapping
    public List<AgenceResponseDTO> findAll() {
        return agenceService.findAll();
    }

    @Operation(summary = "Consulter une agence")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Agence trouvee"), @ApiResponse(responseCode = "404", description = "Agence introuvable")})
    @GetMapping("/{id}")
    public AgenceResponseDTO findById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return agenceService.findById(id);
    }

    @Operation(summary = "Creer une agence")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Agence creee"), @ApiResponse(responseCode = "400", description = "Requete invalide")})
    @PostMapping
    public ResponseEntity<AgenceResponseDTO> create(@Valid @RequestBody AgenceDTO agence) {
        return ResponseEntity.status(HttpStatus.CREATED).body(agenceService.create(agence));
    }

    @Operation(summary = "Modifier une agence")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Agence modifiee"), @ApiResponse(responseCode = "400", description = "Requete invalide"), @ApiResponse(responseCode = "404", description = "Agence introuvable")})
    @PutMapping("/{id}")
    public AgenceResponseDTO update(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id,
                         @Valid @RequestBody AgenceDTO agence) {
        return agenceService.update(id, agence);
    }

    @Operation(summary = "Supprimer une agence")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Agence supprimee"), @ApiResponse(responseCode = "404", description = "Agence introuvable")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        agenceService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
