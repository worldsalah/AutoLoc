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
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;
import tn.esprit.autoloc.service.IVehiculeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@Tag(name = "Vehicules", description = "API de gestion des vehicules")
@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Lister tous les vehicules")
    @ApiResponse(responseCode = "200", description = "Liste retournee avec succes")
    @GetMapping
    public List<VehiculeResponseDTO> findAll() {
        return vehiculeService.findAll();
    }

    @Operation(summary = "Consulter un vehicule par identifiant")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Ressource trouvee"), @ApiResponse(responseCode = "404", description = "Ressource introuvable")})
    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@Parameter(description = "Identifiant du vehicule") @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @Operation(summary = "Creer un vehicule")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Ressource creee"), @ApiResponse(responseCode = "400", description = "Requete invalide")})
    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeDTO vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(vehicule));
    }

    @Operation(summary = "Modifier un vehicule")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Ressource modifiee"), @ApiResponse(responseCode = "400", description = "Requete invalide"), @ApiResponse(responseCode = "404", description = "Ressource introuvable")})
    @PutMapping("/{id}")
    public VehiculeResponseDTO update(@Parameter(description = "Identifiant du vehicule") @PathVariable Long id,
                           @Valid @RequestBody VehiculeDTO vehicule) {
        return vehiculeService.update(id, vehicule);
    }

    @Operation(summary = "Supprimer un vehicule")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Ressource supprimee"), @ApiResponse(responseCode = "404", description = "Ressource introuvable")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@Parameter(description = "Identifiant du vehicule") @PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
