package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.dto.EquipementDTO;
import tn.esprit.autoloc.dto.EquipementResponseDTO;

public final class EquipementMapper {
    private EquipementMapper() {
    }

    public static EquipementResponseDTO toResponse(Equipement entity) {
        if (entity == null) return null;
        return new EquipementResponseDTO(entity.getIdEquipement(), entity.getLibelle());
    }

    public static Equipement toEntity(EquipementDTO dto) {
        if (dto == null) return null;
        Equipement entity = new Equipement();
        entity.setLibelle(dto.getLibelle());
        return entity;
    }

    public static void updateEntity(Equipement entity, EquipementDTO dto) {
        entity.setLibelle(dto.getLibelle());
    }
}
