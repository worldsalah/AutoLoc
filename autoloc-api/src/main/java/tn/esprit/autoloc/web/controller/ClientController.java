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
import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.dto.ClientResponseDTO;
import tn.esprit.autoloc.service.IClientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

@Tag(name = "Clients", description = "API de gestion des clients")
@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final IClientService clientService;

    @Operation(summary = "Lister tous les clients")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Liste retournee avec succes")})
    @GetMapping
    public List<ClientResponseDTO> findAll() {
        return clientService.findAll();
    }

    @Operation(summary = "Consulter un client")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Client trouve"), @ApiResponse(responseCode = "404", description = "Client introuvable")})
    @GetMapping("/{id}")
    public ClientResponseDTO findById(@Parameter(description = "Identifiant du client") @PathVariable Long id) {
        return clientService.findById(id);
    }

    @Operation(summary = "Creer un client")
    @ApiResponses({@ApiResponse(responseCode = "201", description = "Client cree"), @ApiResponse(responseCode = "400", description = "Requete invalide")})
    @PostMapping
    public ResponseEntity<ClientResponseDTO> create(@Valid @RequestBody ClientDTO client) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clientService.create(client));
    }

    @Operation(summary = "Modifier un client")
    @ApiResponses({@ApiResponse(responseCode = "200", description = "Client modifie"), @ApiResponse(responseCode = "400", description = "Requete invalide"), @ApiResponse(responseCode = "404", description = "Client introuvable")})
    @PutMapping("/{id}")
    public ClientResponseDTO update(@Parameter(description = "Identifiant du client") @PathVariable Long id,
                         @Valid @RequestBody ClientDTO client) {
        return clientService.update(id, client);
    }

    @Operation(summary = "Supprimer un client")
    @ApiResponses({@ApiResponse(responseCode = "204", description = "Client supprime"), @ApiResponse(responseCode = "404", description = "Client introuvable")})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@Parameter(description = "Identifiant du client") @PathVariable Long id) {
        clientService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
