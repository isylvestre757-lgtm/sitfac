package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.service.dto.FactureGlobaleDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class FactureGlobaleMapperImpl implements FactureGlobaleMapper {

    @Override
    public FactureGlobale toEntity(FactureGlobaleDTO dto) {
        if ( dto == null ) {
            return null;
        }

        FactureGlobale factureGlobale = new FactureGlobale();

        factureGlobale.setId( dto.getId() );
        factureGlobale.setCode( dto.getCode() );
        factureGlobale.setNumero( dto.getNumero() );
        factureGlobale.setInsertUserId( dto.getInsertUserId() );
        factureGlobale.setUpdateUserId( dto.getUpdateUserId() );
        factureGlobale.setVersion( dto.getVersion() );
        factureGlobale.setMontant( dto.getMontant() );
        factureGlobale.setEstGratuit( dto.getEstGratuit() );
        factureGlobale.setDateDebut( dto.getDateDebut() );
        factureGlobale.setDateFin( dto.getDateFin() );
        factureGlobale.setPrestataireId( dto.getPrestataireId() );
        factureGlobale.setAssureurId( dto.getAssureurId() );
        factureGlobale.setNbrFacturesIndiv( dto.getNbrFacturesIndiv() );
        factureGlobale.setDescription( dto.getDescription() );
        factureGlobale.setEtat( dto.getEtat() );
        factureGlobale.setNbrPatient( dto.getNbrPatient() );
        factureGlobale.setTiersPayant( dto.getTiersPayant() );
        factureGlobale.setTicketModerateur( dto.getTicketModerateur() );
        factureGlobale.setTypeBeneficiaireId( dto.getTypeBeneficiaireId() );
        factureGlobale.setInsertDate( dto.getInsertDate() );
        factureGlobale.setUpdateDate( dto.getUpdateDate() );
        factureGlobale.setDateEmission( dto.getDateEmission() );
        factureGlobale.setDateReception( dto.getDateReception() );
        factureGlobale.setTypeStructureId( dto.getTypeStructureId() );
        factureGlobale.setRegionId( dto.getRegionId() );
        factureGlobale.setDepartementId( dto.getDepartementId() );
        factureGlobale.setCommuneId( dto.getCommuneId() );
        factureGlobale.setCodeDistrict( dto.getCodeDistrict() );
        factureGlobale.setCodeTypeStructure( dto.getCodeTypeStructure() );
        factureGlobale.setIdUserInterventionDistrict( dto.getIdUserInterventionDistrict() );
        factureGlobale.setDateInterventionDistrict( dto.getDateInterventionDistrict() );
        factureGlobale.setIdUserEnvoiDistrict( dto.getIdUserEnvoiDistrict() );
        factureGlobale.setDateEnvoiDistrict( dto.getDateEnvoiDistrict() );

        return factureGlobale;
    }

    @Override
    public FactureGlobaleDTO toDto(FactureGlobale entity) {
        if ( entity == null ) {
            return null;
        }

        FactureGlobaleDTO factureGlobaleDTO = new FactureGlobaleDTO();

        factureGlobaleDTO.setEstGratuit( entity.getEstGratuit() );
        factureGlobaleDTO.setId( entity.getId() );
        factureGlobaleDTO.setCode( entity.getCode() );
        factureGlobaleDTO.setNumero( entity.getNumero() );
        factureGlobaleDTO.setInsertUserId( entity.getInsertUserId() );
        factureGlobaleDTO.setUpdateUserId( entity.getUpdateUserId() );
        factureGlobaleDTO.setVersion( entity.getVersion() );
        factureGlobaleDTO.setInsertDate( entity.getInsertDate() );
        factureGlobaleDTO.setUpdateDate( entity.getUpdateDate() );
        factureGlobaleDTO.setDateEmission( entity.getDateEmission() );
        factureGlobaleDTO.setDateReception( entity.getDateReception() );
        factureGlobaleDTO.setMontant( entity.getMontant() );
        factureGlobaleDTO.setDateDebut( entity.getDateDebut() );
        factureGlobaleDTO.setDateFin( entity.getDateFin() );
        factureGlobaleDTO.setPrestataireId( entity.getPrestataireId() );
        factureGlobaleDTO.setAssureurId( entity.getAssureurId() );
        factureGlobaleDTO.setNbrFacturesIndiv( entity.getNbrFacturesIndiv() );
        factureGlobaleDTO.setDescription( entity.getDescription() );
        factureGlobaleDTO.setEtat( entity.getEtat() );
        factureGlobaleDTO.setNbrPatient( entity.getNbrPatient() );
        factureGlobaleDTO.setTiersPayant( entity.getTiersPayant() );
        factureGlobaleDTO.setTicketModerateur( entity.getTicketModerateur() );
        factureGlobaleDTO.setTypeBeneficiaireId( entity.getTypeBeneficiaireId() );
        factureGlobaleDTO.setCodeDistrict( entity.getCodeDistrict() );
        factureGlobaleDTO.setIdUserInterventionDistrict( entity.getIdUserInterventionDistrict() );
        factureGlobaleDTO.setDateInterventionDistrict( entity.getDateInterventionDistrict() );
        factureGlobaleDTO.setIdUserEnvoiDistrict( entity.getIdUserEnvoiDistrict() );
        factureGlobaleDTO.setDateEnvoiDistrict( entity.getDateEnvoiDistrict() );
        factureGlobaleDTO.setCodeTypeStructure( entity.getCodeTypeStructure() );
        factureGlobaleDTO.setTypeStructureId( entity.getTypeStructureId() );
        factureGlobaleDTO.setRegionId( entity.getRegionId() );
        factureGlobaleDTO.setDepartementId( entity.getDepartementId() );
        factureGlobaleDTO.setCommuneId( entity.getCommuneId() );

        return factureGlobaleDTO;
    }

    @Override
    public List<FactureGlobale> toEntity(List<FactureGlobaleDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<FactureGlobale> list = new ArrayList<FactureGlobale>( dtoList.size() );
        for ( FactureGlobaleDTO factureGlobaleDTO : dtoList ) {
            list.add( toEntity( factureGlobaleDTO ) );
        }

        return list;
    }

    @Override
    public List<FactureGlobaleDTO> toDto(List<FactureGlobale> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<FactureGlobaleDTO> list = new ArrayList<FactureGlobaleDTO>( entityList.size() );
        for ( FactureGlobale factureGlobale : entityList ) {
            list.add( toDto( factureGlobale ) );
        }

        return list;
    }
}
