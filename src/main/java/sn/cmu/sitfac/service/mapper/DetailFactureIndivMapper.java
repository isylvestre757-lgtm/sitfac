package sn.cmu.sitfac.service.mapper;

import org.mapstruct.*;
import sn.cmu.sitfac.domain.DetailFactureIndiv;
import sn.cmu.sitfac.service.dto.DetailFactureIndivDTO;

/**
 * Mapper for the entity {@link DetailFactureIndiv} and its DTO {@link DetailFactureIndivDTO}.
 */
@Mapper(componentModel = "spring")
public interface DetailFactureIndivMapper extends EntityMapper<DetailFactureIndivDTO, DetailFactureIndiv> {}
