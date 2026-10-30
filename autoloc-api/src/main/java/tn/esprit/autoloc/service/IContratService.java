package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.dto.ContratResponseDTO;

public interface IContratService {
    ContratResponseDTO create(ContratDTO contrat);
    ContratResponseDTO findById(Long id);
    List<ContratResponseDTO> findAll();
    ContratResponseDTO update(Long id, ContratDTO contrat);
    void deleteById(Long id);
}
