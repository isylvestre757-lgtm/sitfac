package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.RendezVousDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity RendezVous and its DTO RendezVousDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface RendezVousMapper extends EntityMapper<RendezVousDTO, RendezVous> {



    default RendezVous fromId(Long id) {
        if (id == null) {
            return null;
        }
        RendezVous rendezVous = new RendezVous();
        rendezVous.setId(id);
        return rendezVous;
    }
}
