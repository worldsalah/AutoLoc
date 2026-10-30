package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;

public final class AgenceMapper {
    private AgenceMapper() {
    }

    public static AgenceResponseDTO toResponse(Agence entity) {
        if (entity == null) return null;
        return new AgenceResponseDTO(entity.getIdAgence(), entity.getNom(), entity.getVille(), entity.getAdresse(), entity.getTelephone());
    }

    public static Agence toEntity(AgenceDTO dto) {
        if (dto == null) return null;
        Agence entity = new Agence();
        entity.setNom(dto.getNom());
        entity.setVille(dto.getVille());
        entity.setAdresse(dto.getAdresse());
        entity.setTelephone(dto.getTelephone());
        return entity;
    }

    public static void updateEntity(Agence entity, AgenceDTO dto) {
        entity.setNom(dto.getNom());
        entity.setVille(dto.getVille());
        entity.setAdresse(dto.getAdresse());
        entity.setTelephone(dto.getTelephone());
    }
}
