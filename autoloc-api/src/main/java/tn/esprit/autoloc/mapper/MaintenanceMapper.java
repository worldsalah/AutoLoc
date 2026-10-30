package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.MaintenanceResponseDTO;

public final class MaintenanceMapper {
    private MaintenanceMapper() {
    }

    public static MaintenanceResponseDTO toResponse(Maintenance entity) {
        if (entity == null) return null;
        MaintenanceResponseDTO dto = new MaintenanceResponseDTO();
        dto.setIdMaintenance(entity.getIdMaintenance());
        dto.setDateDebut(entity.getDateDebut());
        dto.setDateFin(entity.getDateFin());
        dto.setDescription(entity.getDescription());
        dto.setVehicule(VehiculeMapper.toResponse(entity.getVehicule()));
        return dto;
    }

    public static Maintenance toEntity(MaintenanceDTO dto) {
        if (dto == null) return null;
        Maintenance entity = new Maintenance();
        entity.setDateDebut(dto.getDateDebut());
        entity.setDateFin(dto.getDateFin());
        entity.setDescription(dto.getDescription());
        if (dto.getVehicule() != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(dto.getVehicule().getIdVehicule());
            entity.setVehicule(vehicule);
        }
        return entity;
    }

    public static void updateEntity(Maintenance entity, MaintenanceDTO dto) {
        entity.setDateDebut(dto.getDateDebut());
        entity.setDateFin(dto.getDateFin());
        entity.setDescription(dto.getDescription());
        if (dto.getVehicule() != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(dto.getVehicule().getIdVehicule());
            entity.setVehicule(vehicule);
        }
    }
}
