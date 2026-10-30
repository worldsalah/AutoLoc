package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;

public interface IAgenceService {
    AgenceResponseDTO create(AgenceDTO agence);
    AgenceResponseDTO findById(Long id);
    List<AgenceResponseDTO> findAll();
    AgenceResponseDTO update(Long id, AgenceDTO agence);
    void deleteById(Long id);
}
