package sn.cmu.sitfac.service.mapper;


import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.PrestataireSoinsDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity {@link PrestataireSoins} and its DTO {@link PrestataireSoinsDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface PrestataireSoinsMapper extends EntityMapper<PrestataireSoinsDTO, PrestataireSoins> {

    default PrestataireSoins fromId(Long id) {
        if (id == null) {
            return null;
        }
        PrestataireSoins prestataireSoins = new PrestataireSoins();
        prestataireSoins.setId(id);
        return prestataireSoins;
    }
}
