package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.MaintenanceResponseDTO;

public interface IMaintenanceService {
    MaintenanceResponseDTO create(MaintenanceDTO maintenance);
    MaintenanceResponseDTO findById(Long id);
    List<MaintenanceResponseDTO> findAll();
    MaintenanceResponseDTO update(Long id, MaintenanceDTO maintenance);
    void deleteById(Long id);
}
