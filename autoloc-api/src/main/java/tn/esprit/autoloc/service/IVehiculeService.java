package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeResponseDTO;

public interface IVehiculeService {
    VehiculeResponseDTO create(VehiculeDTO vehicule);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResponseDTO> findAll();
    VehiculeResponseDTO update(Long id, VehiculeDTO vehicule);
    void deleteById(Long id);
}
