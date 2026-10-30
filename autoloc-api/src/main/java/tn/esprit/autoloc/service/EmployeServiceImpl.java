package tn.esprit.autoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.dto.EmployeResponseDTO;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.repository.IAgenceRepository;
import tn.esprit.autoloc.repository.IEmployeRepository;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;

    @Override
    @Transactional
    public EmployeResponseDTO create(EmployeDTO employe) {
        Employe entity = EmployeMapper.toEntity(employe);
        entity.setAgence(resolveAgence(entity.getAgence()));
        return EmployeMapper.toResponse(employeRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public EmployeResponseDTO findById(Long id) {
        return EmployeMapper.toResponse(employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeResponseDTO> findAll() {
        return employeRepository.findAll().stream().map(EmployeMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public EmployeResponseDTO update(Long id, EmployeDTO employe) {
        Employe existant = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
        EmployeMapper.updateEntity(existant, employe);
        existant.setAgence(resolveAgence(existant.getAgence()));
        return EmployeMapper.toResponse(employeRepository.save(existant));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employe", id);
        }
        employeRepository.deleteById(id);
    }

    private Agence resolveAgence(Agence agence) {
        if (agence == null || agence.getIdAgence() == null) {
            throw new IllegalArgumentException("L'identifiant de l'agence est obligatoire");
        }
        return agenceRepository.findById(agence.getIdAgence())
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agence.getIdAgence()));
    }
}
