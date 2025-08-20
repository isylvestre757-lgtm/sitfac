package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.OrdonnanceTraitementDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity OrdonnanceTraitement and its DTO OrdonnanceTraitementDTO.
 */
@Mapper(componentModel = "spring", uses = {OrdonnanceMapper.class})
public interface OrdonnanceTraitementMapper extends EntityMapper<OrdonnanceTraitementDTO, OrdonnanceTraitement> {

    @Mapping(source = "ordonnance", target = "ordonnance")
    OrdonnanceTraitementDTO toDto(OrdonnanceTraitement ordonnanceTraitement);

    @Mapping(source = "ordonnance", target = "ordonnance")
    OrdonnanceTraitement toEntity(OrdonnanceTraitementDTO ordonnanceTraitementDTO);

    default OrdonnanceTraitement fromId(Long id) {
        if (id == null) {
            return null;
        }
        OrdonnanceTraitement ordonnanceTraitement = new OrdonnanceTraitement();
        ordonnanceTraitement.setId(id);
        return ordonnanceTraitement;
    }
}
