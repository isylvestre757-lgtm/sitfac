package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.LogTraitementFactIndivDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity LogTraitementFactIndiv and its DTO LogTraitementFactIndivDTO.
 */
@Mapper(componentModel = "spring", uses = {FactureIndividuelMapper.class, FactureGlobaleMapper.class})
public interface LogTraitementFactIndivMapper extends EntityMapper<LogTraitementFactIndivDTO, LogTraitementFactIndiv> {

    @Mapping(source = "factureIndividuel.id", target = "factureIndividuelId")
    @Mapping(source = "factureGlobale.id", target = "factureGlobaleId")
    LogTraitementFactIndivDTO toDto(LogTraitementFactIndiv logTraitementFactIndiv);

    @Mapping(source = "factureIndividuelId", target = "factureIndividuel")
    @Mapping(source = "factureGlobaleId", target = "factureGlobale")
    LogTraitementFactIndiv toEntity(LogTraitementFactIndivDTO logTraitementFactIndivDTO);

    default LogTraitementFactIndiv fromId(Long id) {
        if (id == null) {
            return null;
        }
        LogTraitementFactIndiv logTraitementFactIndiv = new LogTraitementFactIndiv();
        logTraitementFactIndiv.setId(id);
        return logTraitementFactIndiv;
    }
}
