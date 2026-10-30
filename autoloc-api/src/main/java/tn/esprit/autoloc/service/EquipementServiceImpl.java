package tn.esprit.autoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.dto.EquipementDTO;
import tn.esprit.autoloc.dto.EquipementResponseDTO;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.mapper.EquipementMapper;
import tn.esprit.autoloc.repository.IEquipementRepository;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;

    @Override
    @Transactional
    public EquipementResponseDTO create(EquipementDTO equipement) {
        return EquipementMapper.toResponse(equipementRepository.save(EquipementMapper.toEntity(equipement)));
    }

    @Override
    @Transactional(readOnly = true)
    public EquipementResponseDTO findById(Long id) {
        return EquipementMapper.toResponse(equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EquipementResponseDTO> findAll() {
        return equipementRepository.findAll().stream().map(EquipementMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public EquipementResponseDTO update(Long id, EquipementDTO equipement) {
        Equipement existant = equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
        EquipementMapper.updateEntity(existant, equipement);
        return EquipementMapper.toResponse(equipementRepository.save(existant));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Equipement", id);
        }
        equipementRepository.deleteById(id);
    }
}
