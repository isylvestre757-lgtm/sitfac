package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.DetailOrdonnancePrestaDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity DetailOrdonnancePresta and its DTO DetailOrdonnancePrestaDTO.
 */
@Mapper(componentModel = "spring", uses = {OrdonnanceMapper.class})
public interface DetailOrdonnancePrestaMapper extends EntityMapper<DetailOrdonnancePrestaDTO, DetailOrdonnancePresta> {

    @Mapping(source = "ordonnance", target = "ordonnance")
    DetailOrdonnancePrestaDTO toDto(DetailOrdonnancePresta detailOrdonnancePresta);

    @Mapping(source = "ordonnance", target = "ordonnance")
    DetailOrdonnancePresta toEntity(DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO);

    default DetailOrdonnancePresta fromId(Long id) {
        if (id == null) {
            return null;
        }
        DetailOrdonnancePresta detailOrdonnancePresta = new DetailOrdonnancePresta();
        detailOrdonnancePresta.setId(id);
        return detailOrdonnancePresta;
    }
}
