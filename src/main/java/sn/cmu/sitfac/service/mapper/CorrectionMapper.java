package sn.cmu.sitfac.service.mapper;

import org.mapstruct.*;
import sn.cmu.sitfac.domain.Correction;
import sn.cmu.sitfac.service.dto.CorrectionDTO;

/**
 * Mapper for the entity {@link Correction} and its DTO {@link CorrectionDTO}.
 */
@Mapper(componentModel = "spring")
public interface CorrectionMapper extends EntityMapper<CorrectionDTO, Correction> {}
