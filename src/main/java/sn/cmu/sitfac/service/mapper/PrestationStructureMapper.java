package sn.cmu.sitfac.service.mapper;


import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.PrestationStructureDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity {@link PrestationStructure} and its DTO {@link PrestationStructureDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface PrestationStructureMapper extends EntityMapper<PrestationStructureDTO, PrestationStructure> {

    default PrestationStructure fromId(Long id) {
        if (id == null) {
            return null;
        }
        PrestationStructure prestationStructure = new PrestationStructure();
        prestationStructure.setId(id);
        return prestationStructure;
    }
}
