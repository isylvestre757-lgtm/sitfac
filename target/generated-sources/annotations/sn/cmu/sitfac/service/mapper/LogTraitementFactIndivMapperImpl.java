package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.domain.LogTraitementFactIndiv;
import sn.cmu.sitfac.service.dto.LogTraitementFactIndivDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class LogTraitementFactIndivMapperImpl implements LogTraitementFactIndivMapper {

    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;
    @Autowired
    private FactureGlobaleMapper factureGlobaleMapper;

    @Override
    public List<LogTraitementFactIndiv> toEntity(List<LogTraitementFactIndivDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<LogTraitementFactIndiv> list = new ArrayList<LogTraitementFactIndiv>( dtoList.size() );
        for ( LogTraitementFactIndivDTO logTraitementFactIndivDTO : dtoList ) {
            list.add( toEntity( logTraitementFactIndivDTO ) );
        }

        return list;
    }

    @Override
    public List<LogTraitementFactIndivDTO> toDto(List<LogTraitementFactIndiv> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<LogTraitementFactIndivDTO> list = new ArrayList<LogTraitementFactIndivDTO>( entityList.size() );
        for ( LogTraitementFactIndiv logTraitementFactIndiv : entityList ) {
            list.add( toDto( logTraitementFactIndiv ) );
        }

        return list;
    }

    @Override
    public LogTraitementFactIndivDTO toDto(LogTraitementFactIndiv logTraitementFactIndiv) {
        if ( logTraitementFactIndiv == null ) {
            return null;
        }

        LogTraitementFactIndivDTO logTraitementFactIndivDTO = new LogTraitementFactIndivDTO();

        Long id = logTraitementFactIndivFactureIndividuelId( logTraitementFactIndiv );
        if ( id != null ) {
            logTraitementFactIndivDTO.setFactureIndividuelId( id );
        }
        Long id1 = logTraitementFactIndivFactureGlobaleId( logTraitementFactIndiv );
        if ( id1 != null ) {
            logTraitementFactIndivDTO.setFactureGlobaleId( id1 );
        }
        logTraitementFactIndivDTO.setId( logTraitementFactIndiv.getId() );
        logTraitementFactIndivDTO.setAssureurId( logTraitementFactIndiv.getAssureurId() );
        logTraitementFactIndivDTO.setPrestataireId( logTraitementFactIndiv.getPrestataireId() );
        logTraitementFactIndivDTO.setCommentaire( logTraitementFactIndiv.getCommentaire() );
        logTraitementFactIndivDTO.setEtat( logTraitementFactIndiv.getEtat() );

        return logTraitementFactIndivDTO;
    }

    @Override
    public LogTraitementFactIndiv toEntity(LogTraitementFactIndivDTO logTraitementFactIndivDTO) {
        if ( logTraitementFactIndivDTO == null ) {
            return null;
        }

        LogTraitementFactIndiv logTraitementFactIndiv = new LogTraitementFactIndiv();

        logTraitementFactIndiv.setFactureIndividuel( factureIndividuelMapper.fromId( logTraitementFactIndivDTO.getFactureIndividuelId() ) );
        logTraitementFactIndiv.setFactureGlobale( factureGlobaleMapper.fromId( logTraitementFactIndivDTO.getFactureGlobaleId() ) );
        logTraitementFactIndiv.setId( logTraitementFactIndivDTO.getId() );
        logTraitementFactIndiv.setAssureurId( logTraitementFactIndivDTO.getAssureurId() );
        logTraitementFactIndiv.setPrestataireId( logTraitementFactIndivDTO.getPrestataireId() );
        logTraitementFactIndiv.setCommentaire( logTraitementFactIndivDTO.getCommentaire() );
        logTraitementFactIndiv.setEtat( logTraitementFactIndivDTO.getEtat() );

        return logTraitementFactIndiv;
    }

    private Long logTraitementFactIndivFactureIndividuelId(LogTraitementFactIndiv logTraitementFactIndiv) {
        if ( logTraitementFactIndiv == null ) {
            return null;
        }
        FactureIndividuel factureIndividuel = logTraitementFactIndiv.getFactureIndividuel();
        if ( factureIndividuel == null ) {
            return null;
        }
        Long id = factureIndividuel.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long logTraitementFactIndivFactureGlobaleId(LogTraitementFactIndiv logTraitementFactIndiv) {
        if ( logTraitementFactIndiv == null ) {
            return null;
        }
        FactureGlobale factureGlobale = logTraitementFactIndiv.getFactureGlobale();
        if ( factureGlobale == null ) {
            return null;
        }
        Long id = factureGlobale.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
