package tn.esprit.autoloc.mapper;

import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.PaiementDTO;
import tn.esprit.autoloc.dto.PaiementResponseDTO;

public final class PaiementMapper {
    private PaiementMapper() {
    }

    public static PaiementResponseDTO toResponse(Paiement entity) {
        if (entity == null) return null;
        PaiementResponseDTO dto = new PaiementResponseDTO();
        dto.setIdPaiement(entity.getIdPaiement());
        dto.setMontant(entity.getMontant());
        dto.setDatePaiement(entity.getDatePaiement());
        dto.setModePaiement(entity.getModePaiement());
        dto.setContratId(entity.getContrat() == null ? null : entity.getContrat().getIdContrat());
        return dto;
    }

    public static Paiement toEntity(PaiementDTO dto) {
        if (dto == null) return null;
        Paiement entity = new Paiement();
        entity.setMontant(dto.getMontant());
        entity.setDatePaiement(dto.getDatePaiement());
        entity.setModePaiement(dto.getModePaiement());
        if (dto.getContrat() != null) {
            Contrat contrat = new Contrat();
            contrat.setIdContrat(dto.getContrat().getIdContrat());
            entity.setContrat(contrat);
        }
        return entity;
    }

    public static void updateEntity(Paiement entity, PaiementDTO dto) {
        entity.setMontant(dto.getMontant());
        entity.setDatePaiement(dto.getDatePaiement());
        entity.setModePaiement(dto.getModePaiement());
        if (dto.getContrat() != null) {
            Contrat contrat = new Contrat();
            contrat.setIdContrat(dto.getContrat().getIdContrat());
            entity.setContrat(contrat);
        }
    }
}
