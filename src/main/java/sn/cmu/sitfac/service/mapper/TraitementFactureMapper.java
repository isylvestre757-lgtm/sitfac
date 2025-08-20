package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.TraitementFactureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity TraitementFacture and its DTO TraitementFactureDTO.
 */
@Mapper(componentModel = "spring", uses = {FactureGlobaleMapper.class, FactureIndividuelMapper.class})
public interface TraitementFactureMapper extends EntityMapper<TraitementFactureDTO, TraitementFacture> {

    @Mapping(source = "factureGlobale", target = "factureGlobale")
    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    TraitementFactureDTO toDto(TraitementFacture traitementFacture);

    @Mapping(source = "factureGlobale", target = "factureGlobale")
    @Mapping(source = "factureIndividuel", target = "factureIndividuel")
    TraitementFacture toEntity(TraitementFactureDTO traitementFactureDTO);

    default TraitementFacture fromId(Long id) {
        if (id == null) {
            return null;
        }
        TraitementFacture traitementFacture = new TraitementFacture();
        traitementFacture.setId(id);
        return traitementFacture;
    }
}
