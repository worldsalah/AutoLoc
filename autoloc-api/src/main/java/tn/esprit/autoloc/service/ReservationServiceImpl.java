package tn.esprit.autoloc.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;
import tn.esprit.autoloc.exception.ResourceNotFoundException;
import tn.esprit.autoloc.mapper.ReservationMapper;
import tn.esprit.autoloc.repository.IClientRepository;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;

    @Override
    @Transactional
    public ReservationResponseDTO create(ReservationDTO reservation) {
        Reservation entity = ReservationMapper.toEntity(reservation);
        validate(entity);
        entity.setClient(resolveClient(entity.getClient()));
        entity.setVehicule(resolveVehicule(entity.getVehicule()));
        return ReservationMapper.toResponse(reservationRepository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public ReservationResponseDTO findById(Long id) {
        return ReservationMapper.toResponse(reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReservationResponseDTO> findAll() {
        return reservationRepository.findAll().stream().map(ReservationMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public ReservationResponseDTO update(Long id, ReservationDTO reservation) {
        Reservation existant = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
        ReservationMapper.updateEntity(existant, reservation);
        validate(existant);
        existant.setClient(resolveClient(existant.getClient()));
        existant.setVehicule(resolveVehicule(existant.getVehicule()));
        return ReservationMapper.toResponse(reservationRepository.save(existant));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }

    private void validate(Reservation e) {
        if (e.getDateDebut() == null) throw new IllegalArgumentException("La date de debut est obligatoire");
        if (e.getDateFin() == null) throw new IllegalArgumentException("La date de fin est obligatoire");
        if (e.getStatut() == null) throw new IllegalArgumentException("Le statut de la reservation est obligatoire");
        if (e.getClient() == null) throw new IllegalArgumentException("Le client est obligatoire");
        if (e.getVehicule() == null) throw new IllegalArgumentException("Le vehicule est obligatoire");
        if (e.getDateFin().isBefore(e.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas etre anterieure a la date de debut");
        }
    }

    private Client resolveClient(Client client) {
        if (client == null || client.getIdClient() == null) {
            throw new IllegalArgumentException("L'identifiant du client est obligatoire");
        }
        return clientRepository.findById(client.getIdClient())
                .orElseThrow(() -> new ResourceNotFoundException("Client", client.getIdClient()));
    }

    private Vehicule resolveVehicule(Vehicule vehicule) {
        if (vehicule == null || vehicule.getIdVehicule() == null) {
            throw new IllegalArgumentException("L'identifiant du vehicule est obligatoire");
        }
        return vehiculeRepository.findById(vehicule.getIdVehicule())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehicule.getIdVehicule()));
    }
}
