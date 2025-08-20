package sn.cmu.sitfac.service.mapper;


import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.FactureGlobaleDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity {@link FactureGlobale} and its DTO {@link FactureGlobaleDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface FactureGlobaleMapper extends EntityMapper<FactureGlobaleDTO, FactureGlobale> {



    default FactureGlobale fromId(Long id) {
        if (id == null) {
            return null;
        }
        FactureGlobale factureGlobale = new FactureGlobale();
        factureGlobale.setId(id);
        return factureGlobale;
    }
}
