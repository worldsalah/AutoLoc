package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.dto.ClientResponseDTO;

import java.time.LocalDate;

public final class ClientMapper {
    private ClientMapper() {
    }

    public static ClientResponseDTO toResponse(Client entity) {
        if (entity == null) return null;
        return new ClientResponseDTO(entity.getIdClient(), entity.getNom(), entity.getPrenom(), entity.getEmail(), entity.getTelephone(), entity.getNumPermis(), entity.getDateInscription());
    }

    public static Client toEntity(ClientDTO dto) {
        if (dto == null) return null;
        Client entity = new Client();
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setEmail(dto.getEmail());
        entity.setTelephone(dto.getTelephone());
        entity.setNumPermis(dto.getNumPermis());
        entity.setDateInscription(dto.getDateInscription());
        return entity;
    }

    public static void updateEntity(Client entity, ClientDTO dto) {
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setEmail(dto.getEmail());
        entity.setTelephone(dto.getTelephone());
        entity.setNumPermis(dto.getNumPermis());
        entity.setDateInscription(dto.getDateInscription());
    }
}
