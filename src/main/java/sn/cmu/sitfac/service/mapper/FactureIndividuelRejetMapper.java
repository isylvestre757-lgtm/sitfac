package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.FactureIndividuelRejetDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity FactureIndividuelRejet and its DTO FactureIndividuelRejetDTO.
 */
@Mapper(componentModel = "spring", uses = {FactureIndividuelMapper.class, MotifRejetFactureMapper.class})
public interface FactureIndividuelRejetMapper extends EntityMapper<FactureIndividuelRejetDTO, FactureIndividuelRejet> {

    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    @Mapping(source = "motifRejetFacture", target = "motifRejetFacture")
    FactureIndividuelRejetDTO toDto(FactureIndividuelRejet factureIndividuelRejet);

    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    @Mapping(source = "motifRejetFacture", target = "motifRejetFacture")
    FactureIndividuelRejet toEntity(FactureIndividuelRejetDTO factureIndividuelRejetDTO);

    default FactureIndividuelRejet fromId(Long id) {
        if (id == null) {
            return null;
        }
        FactureIndividuelRejet factureIndividuelRejet = new FactureIndividuelRejet();
        factureIndividuelRejet.setId(id);
        return factureIndividuelRejet;
    }
}
