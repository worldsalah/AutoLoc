package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.dto.ContratDTO;
import tn.esprit.autoloc.dto.ContratResponseDTO;
import tn.esprit.autoloc.dto.PaiementResponseDTO;

import java.util.ArrayList;
import java.util.List;

public final class ContratMapper {
    private ContratMapper() {
    }

    public static ContratResponseDTO toResponse(Contrat entity) {
        if (entity == null) return null;
        ContratResponseDTO dto = new ContratResponseDTO();
        dto.setIdContrat(entity.getIdContrat());
        dto.setDateSignature(entity.getDateSignature());
        dto.setMontantTotal(entity.getMontantTotal());
        dto.setValide(entity.isValide());
        dto.setReservation(ReservationMapper.toResponse(entity.getReservation()));
        List<PaiementResponseDTO> paiements = new ArrayList<>();
        if (entity.getPaiements() != null) {
            for (Paiement paiement : entity.getPaiements()) {
                paiements.add(PaiementMapper.toResponse(paiement));
            }
        }
        dto.setPaiements(paiements);
        return dto;
    }

    public static Contrat toEntity(ContratDTO dto) {
        if (dto == null) return null;
        Contrat entity = new Contrat();
        entity.setDateSignature(dto.getDateSignature());
        entity.setMontantTotal(dto.getMontantTotal());
        entity.setValide(dto.isValide());
        if (dto.getReservation() != null) {
            Reservation reservation = new Reservation();
            reservation.setIdReservation(dto.getReservation().getIdReservation());
            entity.setReservation(reservation);
        }
        return entity;
    }

    public static void updateEntity(Contrat entity, ContratDTO dto) {
        entity.setDateSignature(dto.getDateSignature());
        entity.setMontantTotal(dto.getMontantTotal());
        entity.setValide(dto.isValide());
        if (dto.getReservation() != null) {
            Reservation reservation = new Reservation();
            reservation.setIdReservation(dto.getReservation().getIdReservation());
            entity.setReservation(reservation);
        }
    }
}
