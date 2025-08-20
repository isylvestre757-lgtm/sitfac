package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity DetailOrdonnance and its DTO DetailOrdonnanceDTO.
 */
@Mapper(componentModel = "spring", uses = {OrdonnanceMapper.class, FactureIndividuelMapper.class})
public interface DetailOrdonnanceMapper extends EntityMapper<DetailOrdonnanceDTO, DetailOrdonnance> {

    @Mapping(source = "ordonnance", target = "ordonnance")
    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    DetailOrdonnanceDTO toDto(DetailOrdonnance detailOrdonnance);

    @Mapping(source = "ordonnance", target = "ordonnance")
    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    DetailOrdonnance toEntity(DetailOrdonnanceDTO detailOrdonnanceDTO);

    default DetailOrdonnance fromId(Long id) {
        if (id == null) {
            return null;
        }
        DetailOrdonnance detailOrdonnance = new DetailOrdonnance();
        detailOrdonnance.setId(id);
        return detailOrdonnance;
    }
}
