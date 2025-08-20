package sn.cmu.sitfac.service.mapper;

import sn.cmu.sitfac.domain.*;
import sn.cmu.sitfac.service.dto.FactureIndividuelDTO;

import org.mapstruct.*;

/**
 * Mapper for the entity FactureIndividuel and its DTO FactureIndividuelDTO.
 */
@Mapper(componentModel = "spring", uses = {})
public interface FactureIndividuelMapper extends EntityMapper<FactureIndividuelDTO, FactureIndividuel> {

    @Mapping(source = "services", target = "services")
    @Mapping(source = "prestataireSoins", target = "prestataireSoins")
    FactureIndividuelDTO toDto(FactureIndividuel factureIndividuel);

    @Mapping(source = "services", target = "services")
    @Mapping(source = "prestataireSoins", target = "prestataireSoins")
    FactureIndividuel toEntity(FactureIndividuelDTO factureIndividuelDTO);

    default FactureIndividuel fromId(Long id) {
        if (id == null) {
            return null;
        }
        FactureIndividuel factureIndividuel = new FactureIndividuel();
        factureIndividuel.setId(id);
        return factureIndividuel;
    }
}
