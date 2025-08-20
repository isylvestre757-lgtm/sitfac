package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.DetailFactureGlobalDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity DetailFactureGlobal and its DTO DetailFactureGlobalDTO.
 */
@Mapper(componentModel = "spring", uses = {FactureGlobaleMapper.class, FactureIndividuelMapper.class})
public interface DetailFactureGlobalMapper extends EntityMapper<DetailFactureGlobalDTO, DetailFactureGlobal> {

    @Mapping(source = "factureGlobale.id", target = "factureGlobaleId")
    @Mapping(source = "factureIndividuel.id", target = "factureIndividuelId")
    DetailFactureGlobalDTO toDto(DetailFactureGlobal detailFactureGlobal);

    @Mapping(source = "factureGlobaleId", target = "factureGlobale")
    @Mapping(source = "factureIndividuelId", target = "factureIndividuel")
    DetailFactureGlobal toEntity(DetailFactureGlobalDTO detailFactureGlobalDTO);

    default DetailFactureGlobal fromId(Long id) {
        if (id == null) {
            return null;
        }
        DetailFactureGlobal detailFactureGlobal = new DetailFactureGlobal();
        detailFactureGlobal.setId(id);
        return detailFactureGlobal;
    }
}
