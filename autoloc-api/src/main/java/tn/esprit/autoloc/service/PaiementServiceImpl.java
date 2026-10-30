package tn.esprit.autoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.dto.PaiementResponseDTO;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.mapper.PaiementMapper;
import tn.esprit.autoloc.repository.IPaiementRepository;

@Service
@RequiredArgsConstructor
public class PaiementServiceImpl implements IPaiementService {

    private final IPaiementRepository paiementRepository;

    @Override
    @Transactional(readOnly = true)
    public PaiementResponseDTO findById(Long id) {
        return PaiementMapper.toResponse(paiementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement", id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaiementResponseDTO> findAll() {
        return paiementRepository.findAll().stream().map(PaiementMapper::toResponse).toList();
    }
}
