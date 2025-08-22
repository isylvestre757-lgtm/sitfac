package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.TraitementFacture;
import sn.cmu.sitfac.service.dto.TraitementFactureDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class TraitementFactureMapperImpl implements TraitementFactureMapper {

    @Autowired
    private FactureGlobaleMapper factureGlobaleMapper;
    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;

    @Override
    public List<TraitementFacture> toEntity(List<TraitementFactureDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TraitementFacture> list = new ArrayList<TraitementFacture>( dtoList.size() );
        for ( TraitementFactureDTO traitementFactureDTO : dtoList ) {
            list.add( toEntity( traitementFactureDTO ) );
        }

        return list;
    }

    @Override
    public List<TraitementFactureDTO> toDto(List<TraitementFacture> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TraitementFactureDTO> list = new ArrayList<TraitementFactureDTO>( entityList.size() );
        for ( TraitementFacture traitementFacture : entityList ) {
            list.add( toDto( traitementFacture ) );
        }

        return list;
    }

    @Override
    public TraitementFactureDTO toDto(TraitementFacture traitementFacture) {
        if ( traitementFacture == null ) {
            return null;
        }

        TraitementFactureDTO traitementFactureDTO = new TraitementFactureDTO();

        traitementFactureDTO.setFactureIndividuel( factureIndividuelMapper.toDto( traitementFacture.getFactureIndividuel() ) );
        traitementFactureDTO.setFactureGlobale( factureGlobaleMapper.toDto( traitementFacture.getFactureGlobale() ) );
        traitementFactureDTO.setId( traitementFacture.getId() );
        traitementFactureDTO.setUserId( traitementFacture.getUserId() );
        traitementFactureDTO.setDateTraitement( traitementFacture.getDateTraitement() );
        traitementFactureDTO.setEtatTraitement( traitementFacture.getEtatTraitement() );
        traitementFactureDTO.setMontant( traitementFacture.getMontant() );
        traitementFactureDTO.setTicketModerateur( traitementFacture.getTicketModerateur() );
        traitementFactureDTO.setPrestataireId( traitementFacture.getPrestataireId() );
        traitementFactureDTO.setServiceTraitant( traitementFacture.getServiceTraitant() );
        traitementFactureDTO.setAssureurId( traitementFacture.getAssureurId() );
        traitementFactureDTO.setMotif( traitementFacture.getMotif() );
        traitementFactureDTO.setCommentaire( traitementFacture.getCommentaire() );
        traitementFactureDTO.setIna( traitementFacture.getIna() );
        traitementFactureDTO.setTiersPayant( traitementFacture.getTiersPayant() );
        traitementFactureDTO.setAssureId( traitementFacture.getAssureId() );

        return traitementFactureDTO;
    }

    @Override
    public TraitementFacture toEntity(TraitementFactureDTO traitementFactureDTO) {
        if ( traitementFactureDTO == null ) {
            return null;
        }

        TraitementFacture traitementFacture = new TraitementFacture();

        traitementFacture.setFactureIndividuel( factureIndividuelMapper.toEntity( traitementFactureDTO.getFactureIndividuel() ) );
        traitementFacture.setFactureGlobale( factureGlobaleMapper.toEntity( traitementFactureDTO.getFactureGlobale() ) );
        traitementFacture.setId( traitementFactureDTO.getId() );
        traitementFacture.setUserId( traitementFactureDTO.getUserId() );
        traitementFacture.setDateTraitement( traitementFactureDTO.getDateTraitement() );
        traitementFacture.setEtatTraitement( traitementFactureDTO.getEtatTraitement() );
        traitementFacture.setMontant( traitementFactureDTO.getMontant() );
        traitementFacture.setTicketModerateur( traitementFactureDTO.getTicketModerateur() );
        traitementFacture.setPrestataireId( traitementFactureDTO.getPrestataireId() );
        traitementFacture.setServiceTraitant( traitementFactureDTO.getServiceTraitant() );
        traitementFacture.setAssureurId( traitementFactureDTO.getAssureurId() );
        traitementFacture.setMotif( traitementFactureDTO.getMotif() );
        traitementFacture.setCommentaire( traitementFactureDTO.getCommentaire() );
        traitementFacture.setIna( traitementFactureDTO.getIna() );
        traitementFacture.setTiersPayant( traitementFactureDTO.getTiersPayant() );
        traitementFacture.setAssureId( traitementFactureDTO.getAssureId() );

        return traitementFacture;
    }
}
