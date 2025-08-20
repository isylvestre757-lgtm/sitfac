package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity DetailOrdonnanceMedic and its DTO DetailOrdonnanceMedicDTO.
 */
@Mapper(componentModel = "spring", uses = {OrdonnanceMapper.class})
public interface DetailOrdonnanceMedicMapper extends EntityMapper<DetailOrdonnanceMedicDTO, DetailOrdonnanceMedic> {

    @Mapping(source = "ordonnance", target = "ordonnance")
    DetailOrdonnanceMedicDTO toDto(DetailOrdonnanceMedic detailOrdonnanceMedic);

    @Mapping(source = "ordonnance", target = "ordonnance")
    DetailOrdonnanceMedic toEntity(DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO);

    default DetailOrdonnanceMedic fromId(Long id) {
        if (id == null) {
            return null;
        }
        DetailOrdonnanceMedic detailOrdonnanceMedic = new DetailOrdonnanceMedic();
        detailOrdonnanceMedic.setId(id);
        return detailOrdonnanceMedic;
    }
}
