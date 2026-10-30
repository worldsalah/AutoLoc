package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.dto.EquipementDTO;
import tn.esprit.autoloc.dto.EquipementResponseDTO;

public interface IEquipementService {
    EquipementResponseDTO create(EquipementDTO equipement);
    EquipementResponseDTO findById(Long id);
    List<EquipementResponseDTO> findAll();
    EquipementResponseDTO update(Long id, EquipementDTO equipement);
    void deleteById(Long id);
}
