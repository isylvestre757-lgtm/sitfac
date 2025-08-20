package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.EnrolUserDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity EnrolUser and its DTO EnrolUserDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface EnrolUserMapper extends EntityMapper<EnrolUserDTO, EnrolUser> {



    default EnrolUser fromId(Long id) {
        if (id == null) {
            return null;
        }
        EnrolUser enrolUser = new EnrolUser();
        enrolUser.setId(id);
        return enrolUser;
    }
}
