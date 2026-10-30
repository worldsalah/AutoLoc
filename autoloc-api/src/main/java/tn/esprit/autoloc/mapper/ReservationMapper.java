package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.ClientRefDTO;
import tn.esprit.autoloc.dto.ReservationDTO;
import tn.esprit.autoloc.dto.ReservationResponseDTO;
import tn.esprit.autoloc.dto.VehiculeRefDTO;

public final class ReservationMapper {
    private ReservationMapper() {
    }

    public static ReservationResponseDTO toResponse(Reservation entity) {
        if (entity == null) return null;
        ReservationResponseDTO dto = new ReservationResponseDTO();
        dto.setIdReservation(entity.getIdReservation());
        dto.setDateDebut(entity.getDateDebut());
        dto.setDateFin(entity.getDateFin());
        dto.setStatut(entity.getStatut());
        dto.setClient(ClientMapper.toResponse(entity.getClient()));
        dto.setVehicule(VehiculeMapper.toResponse(entity.getVehicule()));
        Contrat contrat = entity.getContrat();
        dto.setContratId(contrat == null ? null : contrat.getIdContrat());
        return dto;
    }

    public static Reservation toEntity(ReservationDTO dto) {
        if (dto == null) return null;
        Reservation entity = new Reservation();
        entity.setDateDebut(dto.getDateDebut());
        entity.setDateFin(dto.getDateFin());
        entity.setStatut(dto.getStatut());
        if (dto.getClient() != null) {
            Client client = new Client();
            client.setIdClient(dto.getClient().getIdClient());
            entity.setClient(client);
        }
        if (dto.getVehicule() != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(dto.getVehicule().getIdVehicule());
            entity.setVehicule(vehicule);
        }
        return entity;
    }

    public static void updateEntity(Reservation entity, ReservationDTO dto) {
        entity.setDateDebut(dto.getDateDebut());
        entity.setDateFin(dto.getDateFin());
        entity.setStatut(dto.getStatut());
        if (dto.getClient() != null) {
            Client client = new Client();
            client.setIdClient(dto.getClient().getIdClient());
            entity.setClient(client);
        }
        if (dto.getVehicule() != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(dto.getVehicule().getIdVehicule());
            entity.setVehicule(vehicule);
        }
    }
}
