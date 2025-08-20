package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.DetailFactureIndivForfaitDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity DetailFactureIndivForfait and its DTO DetailFactureIndivForfaitDTO.
 */
@Mapper(componentModel = "spring", uses = {FactureIndividuelMapper.class})
public interface DetailFactureIndivForfaitMapper extends EntityMapper<DetailFactureIndivForfaitDTO, DetailFactureIndivForfait> {

    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    DetailFactureIndivForfaitDTO toDto(DetailFactureIndivForfaitDTO detailFactureIndivForfaitDTO);

    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    DetailFactureIndivForfait toEntity(DetailFactureIndivForfaitDTO detailFactureIndivForfaitDTO);

    default DetailFactureIndivForfait fromId(Long id) {
        if (id == null) {
            return null;
        }
        DetailFactureIndivForfait detailFactureIndivForfait = new DetailFactureIndivForfait();
        detailFactureIndivForfait.setId(id);
        return detailFactureIndivForfait;
    }


}
