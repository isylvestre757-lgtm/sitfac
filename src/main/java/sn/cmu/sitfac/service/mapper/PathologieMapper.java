package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.PathologieDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity Pathologie and its DTO PathologieDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface PathologieMapper extends EntityMapper<PathologieDTO, Pathologie> {



    default Pathologie fromId(Long id) {
        if (id == null) {
            return null;
        }
        Pathologie pathologie = new Pathologie();
        pathologie.setId(id);
        return pathologie;
    }
}
