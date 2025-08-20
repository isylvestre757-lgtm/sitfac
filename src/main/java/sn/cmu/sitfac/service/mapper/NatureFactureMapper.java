package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.NatureFactureDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity NatureFacture and its DTO NatureFactureDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface NatureFactureMapper extends EntityMapper<NatureFactureDTO, NatureFacture> {



    default NatureFacture fromId(Long id) {
        if (id == null) {
            return null;
        }
        NatureFacture natureFacture = new NatureFacture();
        natureFacture.setId(id);
        return natureFacture;
    }
}
