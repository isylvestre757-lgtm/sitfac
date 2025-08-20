package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.MotifRejetFactureDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity MotifRejetFacture and its DTO MotifRejetFactureDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface MotifRejetFactureMapper extends EntityMapper<MotifRejetFactureDTO, MotifRejetFacture> {



    default MotifRejetFacture fromId(Long id) {
        if (id == null) {
            return null;
        }
        MotifRejetFacture motifRejetFacture = new MotifRejetFacture();
        motifRejetFacture.setId(id);
        return motifRejetFacture;
    }
}
