package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.dto.EmployeResponseDTO;

public final class EmployeMapper {
    private EmployeMapper() {
    }

    public static EmployeResponseDTO toResponse(Employe entity) {
        if (entity == null) return null;
        EmployeResponseDTO dto = new EmployeResponseDTO();
        dto.setIdEmploye(entity.getIdEmploye());
        dto.setNom(entity.getNom());
        dto.setPrenom(entity.getPrenom());
        dto.setRole(entity.getRole());
        dto.setAgence(AgenceMapper.toResponse(entity.getAgence()));
        return dto;
    }

    public static Employe toEntity(EmployeDTO dto) {
        if (dto == null) return null;
        Employe entity = new Employe();
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setRole(dto.getRole());
        if (dto.getAgence() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(dto.getAgence().getIdAgence());
            entity.setAgence(agence);
        }
        return entity;
    }

    public static void updateEntity(Employe entity, EmployeDTO dto) {
        entity.setNom(dto.getNom());
        entity.setPrenom(dto.getPrenom());
        entity.setRole(dto.getRole());
        if (dto.getAgence() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(dto.getAgence().getIdAgence());
            entity.setAgence(agence);
        }
    }
}
