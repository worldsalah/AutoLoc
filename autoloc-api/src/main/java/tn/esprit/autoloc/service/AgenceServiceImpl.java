package tn.esprit.autoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceResponseDTO;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.IAgenceRepository;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;

    @Override
    @Transactional
    public AgenceResponseDTO create(AgenceDTO agence) {
        Agence entity = AgenceMapper.toEntity(agence);
        return AgenceMapper.toResponse(agenceRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public AgenceResponseDTO findById(Long id) {
        return AgenceMapper.toResponse(agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AgenceResponseDTO> findAll() {
        return agenceRepository.findAll().stream().map(AgenceMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public AgenceResponseDTO update(Long id, AgenceDTO agence) {
        Agence existant = agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
        AgenceMapper.updateEntity(existant, agence);
        return AgenceMapper.toResponse(agenceRepository.save(existant));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        agenceRepository.deleteById(id);
    }
}
