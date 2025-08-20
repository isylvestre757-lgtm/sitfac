package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.FactureindividuellePathologieDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity FactureindividuellePathologie and its DTO FactureindividuellePathologieDTO.
 */
@Mapper(componentModel = "spring", uses = {FactureIndividuelMapper.class, PathologieMapper.class})
public interface FactureindividuellePathologieMapper extends EntityMapper<FactureindividuellePathologieDTO, FactureindividuellePathologie> {

    @Mapping(source = "factureIndividuel.id", target = "factureIndividuelId")
    @Mapping(source = "pathologie.id", target = "pathologieId")
    FactureindividuellePathologieDTO toDto(FactureindividuellePathologie factureindividuellePathologie);

    @Mapping(source = "factureIndividuelId", target = "factureIndividuel")
    @Mapping(source = "pathologieId", target = "pathologie")
    FactureindividuellePathologie toEntity(FactureindividuellePathologieDTO factureindividuellePathologieDTO);

    default FactureindividuellePathologie fromId(Long id) {
        if (id == null) {
            return null;
        }
        FactureindividuellePathologie factureindividuellePathologie = new FactureindividuellePathologie();
        factureindividuellePathologie.setId(id);
        return factureindividuellePathologie;
    }
}
