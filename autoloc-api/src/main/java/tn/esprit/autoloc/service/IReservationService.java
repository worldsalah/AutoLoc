package tn.esprit.autoloc.service;

import java.util.List;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;

public interface IReservationService {
    ReservationResponseDTO create(ReservationDTO reservation);
    ReservationResponseDTO findById(Long id);
    List<ReservationResponseDTO> findAll();
    ReservationResponseDTO update(Long id, ReservationDTO reservation);
    void deleteById(Long id);
}
