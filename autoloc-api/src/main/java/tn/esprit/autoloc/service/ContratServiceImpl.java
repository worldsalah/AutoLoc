package tn.esprit.autoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.dto.ContratResponseDTO;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.mapper.ContratMapper;
import tn.esprit.autoloc.repository.IContratRepository;
import tn.esprit.autoloc.repository.IReservationRepository;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;

    @Override
    @Transactional
    public ContratResponseDTO create(ContratDTO contrat) {
        Contrat entity = ContratMapper.toEntity(contrat);
        validate(entity);
        entity.setReservation(resolveReservation(entity.getReservation()));
        return ContratMapper.toResponse(contratRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public ContratResponseDTO findById(Long id) {
        return ContratMapper.toResponse(contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContratResponseDTO> findAll() {
        return contratRepository.findAll().stream().map(ContratMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public ContratResponseDTO update(Long id, ContratDTO contrat) {
        Contrat existant = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
        ContratMapper.updateEntity(existant, contrat);
        validate(existant);
        existant.setReservation(resolveReservation(existant.getReservation()));
        return ContratMapper.toResponse(contratRepository.save(existant));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!contratRepository.existsById(id)) {
            throw new ResourceNotFoundException("Contrat", id);
        }
        contratRepository.deleteById(id);
    }

    private void validate(Contrat e) {
        if (e.getDateSignature() == null) throw new IllegalArgumentException("La date de signature est obligatoire");
        if (e.getReservation() == null) throw new IllegalArgumentException("La reservation du contrat est obligatoire");
        if (e.getMontantTotal() == null) throw new IllegalArgumentException("Le montant total est obligatoire");
        if (e.getMontantTotal().signum() < 0) throw new IllegalArgumentException("Le montant total ne peut pas etre negatif");
    }

    private Reservation resolveReservation(Reservation reservation) {
        if (reservation == null || reservation.getIdReservation() == null) {
            throw new IllegalArgumentException("L'identifiant de la reservation est obligatoire");
        }
        return reservationRepository.findById(reservation.getIdReservation())
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservation.getIdReservation()));
    }
}
