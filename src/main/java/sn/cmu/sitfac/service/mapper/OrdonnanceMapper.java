package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.OrdonnanceDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity Ordonnance and its DTO OrdonnanceDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface OrdonnanceMapper extends EntityMapper<OrdonnanceDTO, Ordonnance> {



    default Ordonnance fromId(Long id) {
        if (id == null) {
            return null;
        }
        Ordonnance ordonnance = new Ordonnance();
        ordonnance.setId(id);
        return ordonnance;
    }
}
