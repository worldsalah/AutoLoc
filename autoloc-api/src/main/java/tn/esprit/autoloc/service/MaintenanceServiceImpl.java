package tn.esprit.autoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.MaintenanceDTO;
import tn.esprit.autoloc.dto.MaintenanceResponseDTO;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.mapper.MaintenanceMapper;
import tn.esprit.autoloc.repository.IMaintenanceRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

@Service
@RequiredArgsConstructor
public class MaintenanceServiceImpl implements IMaintenanceService {

    private final IMaintenanceRepository maintenanceRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Override
    @Transactional
    public MaintenanceResponseDTO create(MaintenanceDTO maintenance) {
        Maintenance entity = MaintenanceMapper.toEntity(maintenance);
        validate(entity);
        entity.setVehicule(resolveVehicule(entity.getVehicule()));
        return MaintenanceMapper.toResponse(maintenanceRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public MaintenanceResponseDTO findById(Long id) {
        return MaintenanceMapper.toResponse(maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MaintenanceResponseDTO> findAll() {
        return maintenanceRepository.findAll().stream().map(MaintenanceMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public MaintenanceResponseDTO update(Long id, MaintenanceDTO maintenance) {
        Maintenance existant = maintenanceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Maintenance", id));
        MaintenanceMapper.updateEntity(existant, maintenance);
        validate(existant);
        existant.setVehicule(resolveVehicule(existant.getVehicule()));
        return MaintenanceMapper.toResponse(maintenanceRepository.save(existant));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Maintenance", id);
        }
        maintenanceRepository.deleteById(id);
    }

    private void validate(Maintenance e) {
        if (e.getDateDebut() == null) {
            throw new IllegalArgumentException("La date de debut est obligatoire");
        }
        if (e.getVehicule() == null) {
            throw new IllegalArgumentException("Le vehicule est obligatoire");
        }
        if (e.getDateFin() != null && e.getDateFin().isBefore(e.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas etre anterieure a la date de debut");
        }
    }

    private Vehicule resolveVehicule(Vehicule vehicule) {
        if (vehicule == null || vehicule.getIdVehicule() == null) {
            throw new IllegalArgumentException("L'identifiant du vehicule est obligatoire");
        }
        return vehiculeRepository.findById(vehicule.getIdVehicule())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehicule.getIdVehicule()));
    }
}
