package sn.cmu.sitfac.service.mapper;


import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.ServicesDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity {@link Services} and its DTO {@link ServicesDTO}.
 */
@Mapper(componentModel = "spring", uses = {})
public interface ServicesMapper extends EntityMapper<ServicesDTO, Services> {



    default Services fromId(Long id) {
        if (id == null) {
            return null;
        }
        Services services = new Services();
        services.setId(id);
        return services;
    }
}
