package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.dto.ClientResponseDTO;

public interface IClientService {
    ClientResponseDTO create(ClientDTO client);
    ClientResponseDTO findById(Long id);
    List<ClientResponseDTO> findAll();
    ClientResponseDTO update(Long id, ClientDTO client);
    void deleteById(Long id);
}
