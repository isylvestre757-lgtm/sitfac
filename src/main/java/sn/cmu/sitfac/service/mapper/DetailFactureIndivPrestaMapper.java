package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.DetailFactureIndivPrestaDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity DetailFactureIndivPresta and its DTO DetailFactureIndivPrestaDTO.
 */
@Mapper(componentModel = "spring", uses = {FactureIndividuelMapper.class})
public interface DetailFactureIndivPrestaMapper extends EntityMapper<DetailFactureIndivPrestaDTO, DetailFactureIndivPresta> {

    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    DetailFactureIndivPrestaDTO toDto(DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO);

    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    DetailFactureIndivPresta toEntity(DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO);

    default DetailFactureIndivPresta fromId(Long id) {
        if (id == null) {
            return null;
        }
        DetailFactureIndivPresta detailFactureIndivPresta = new DetailFactureIndivPresta();
        detailFactureIndivPresta.setId(id);
        return detailFactureIndivPresta;
    }


}
