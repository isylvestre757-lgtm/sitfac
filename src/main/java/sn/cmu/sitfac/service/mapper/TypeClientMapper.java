package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.TypeClientDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity TypeClient and its DTO TypeClientDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface TypeClientMapper extends EntityMapper<TypeClientDTO, TypeClient> {



    default TypeClient fromId(Long id) {
        if (id == null) {
            return null;
        }
        TypeClient typeClient = new TypeClient();
        typeClient.setId(id);
        return typeClient;
    }
}
