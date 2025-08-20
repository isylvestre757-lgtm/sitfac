package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.FactureGlobaleRejetDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity FactureGlobaleRejet and its DTO FactureGlobaleRejetDTO.
 */
@Mapper(componentModel = "spring", uses = {FactureGlobaleMapper.class, MotifRejetFactureMapper.class})
public interface FactureGlobaleRejetMapper extends EntityMapper<FactureGlobaleRejetDTO, FactureGlobaleRejet> {

    @Mapping(source = "factureGlobale", target = "factureGlobale")
    @Mapping(source = "motifRejetFacture", target = "motifRejetFacture")
    FactureGlobaleRejetDTO toDto(FactureGlobaleRejet factureGlobaleRejet);

    @Mapping(source = "factureGlobale", target = "factureGlobale")
    @Mapping(source = "motifRejetFacture", target = "motifRejetFacture")
    FactureGlobaleRejet toEntity(FactureGlobaleRejetDTO factureGlobaleRejetDTO);

    default FactureGlobaleRejet fromId(Long id) {
        if (id == null) {
            return null;
        }
        FactureGlobaleRejet factureGlobaleRejet = new FactureGlobaleRejet();
        factureGlobaleRejet.setId(id);
        return factureGlobaleRejet;
    }
}
