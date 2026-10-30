package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.dto.EmployeResponseDTO;

public interface IEmployeService {
    EmployeResponseDTO create(EmployeDTO employe);
    EmployeResponseDTO findById(Long id);
    List<EmployeResponseDTO> findAll();
    EmployeResponseDTO update(Long id, EmployeDTO employe);
    void deleteById(Long id);
}
