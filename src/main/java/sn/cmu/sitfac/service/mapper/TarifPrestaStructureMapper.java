package sn.cmu.sitfac.service.mapper;


import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.TarifPrestaStructureDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity {@link TarifPrestaStructure} and its DTO {@link TarifPrestaStructureDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TarifPrestaStructureMapper extends EntityMapper<TarifPrestaStructureDTO, TarifPrestaStructure> {



    default TarifPrestaStructure fromId(Long id) {
        if (id == null) {
            return null;
        }
        TarifPrestaStructure tarifPrestaStructure = new TarifPrestaStructure();
        tarifPrestaStructure.setId(id);
        return tarifPrestaStructure;
    }
}
