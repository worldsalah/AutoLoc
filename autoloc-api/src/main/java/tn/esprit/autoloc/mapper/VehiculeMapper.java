package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.AgenceRefDTO;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;

public final class VehiculeMapper {
    private VehiculeMapper() {
    }

    public static VehiculeResponseDTO toResponse(Vehicule entity) {
        if (entity == null) return null;
        VehiculeResponseDTO dto = new VehiculeResponseDTO();
        dto.setIdVehicule(entity.getIdVehicule());
        dto.setImmatriculation(entity.getImmatriculation());
        dto.setMarque(entity.getMarque());
        dto.setModele(entity.getModele());
        dto.setCategorie(entity.getCategorie());
        dto.setTarifJournalier(entity.getTarifJournalier());
        dto.setStatut(entity.getStatut());
        dto.setAgence(AgenceMapper.toResponse(entity.getAgence()));
        return dto;
    }

    public static Vehicule toEntity(VehiculeDTO dto) {
        if (dto == null) return null;
        Vehicule entity = new Vehicule();
        entity.setImmatriculation(dto.getImmatriculation());
        entity.setMarque(dto.getMarque());
        entity.setModele(dto.getModele());
        entity.setCategorie(dto.getCategorie());
        entity.setTarifJournalier(dto.getTarifJournalier());
        entity.setStatut(dto.getStatut());
        if (dto.getAgence() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(dto.getAgence().getIdAgence());
            entity.setAgence(agence);
        }
        return entity;
    }

    public static void updateEntity(Vehicule entity, VehiculeDTO dto) {
        entity.setImmatriculation(dto.getImmatriculation());
        entity.setMarque(dto.getMarque());
        entity.setModele(dto.getModele());
        entity.setCategorie(dto.getCategorie());
        entity.setTarifJournalier(dto.getTarifJournalier());
        entity.setStatut(dto.getStatut());
        if (dto.getAgence() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(dto.getAgence().getIdAgence());
            entity.setAgence(agence);
        }
    }
}
