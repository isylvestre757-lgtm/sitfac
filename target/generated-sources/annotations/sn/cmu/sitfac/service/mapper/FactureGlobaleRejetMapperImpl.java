package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.FactureGlobaleRejet;
import sn.cmu.sitfac.service.dto.FactureGlobaleRejetDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class FactureGlobaleRejetMapperImpl implements FactureGlobaleRejetMapper {

    @Autowired
    private FactureGlobaleMapper factureGlobaleMapper;
    @Autowired
    private MotifRejetFactureMapper motifRejetFactureMapper;

    @Override
    public List<FactureGlobaleRejet> toEntity(List<FactureGlobaleRejetDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<FactureGlobaleRejet> list = new ArrayList<FactureGlobaleRejet>( dtoList.size() );
        for ( FactureGlobaleRejetDTO factureGlobaleRejetDTO : dtoList ) {
            list.add( toEntity( factureGlobaleRejetDTO ) );
        }

        return list;
    }

    @Override
    public List<FactureGlobaleRejetDTO> toDto(List<FactureGlobaleRejet> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<FactureGlobaleRejetDTO> list = new ArrayList<FactureGlobaleRejetDTO>( entityList.size() );
        for ( FactureGlobaleRejet factureGlobaleRejet : entityList ) {
            list.add( toDto( factureGlobaleRejet ) );
        }

        return list;
    }

    @Override
    public FactureGlobaleRejetDTO toDto(FactureGlobaleRejet factureGlobaleRejet) {
        if ( factureGlobaleRejet == null ) {
            return null;
        }

        FactureGlobaleRejetDTO factureGlobaleRejetDTO = new FactureGlobaleRejetDTO();

        factureGlobaleRejetDTO.setMotifRejetFacture( motifRejetFactureMapper.toDto( factureGlobaleRejet.getMotifRejetFacture() ) );
        factureGlobaleRejetDTO.setFactureGlobale( factureGlobaleMapper.toDto( factureGlobaleRejet.getFactureGlobale() ) );
        factureGlobaleRejetDTO.setId( factureGlobaleRejet.getId() );
        factureGlobaleRejetDTO.setCommentaire( factureGlobaleRejet.getCommentaire() );
        factureGlobaleRejetDTO.setDateRejet( factureGlobaleRejet.getDateRejet() );

        return factureGlobaleRejetDTO;
    }

    @Override
    public FactureGlobaleRejet toEntity(FactureGlobaleRejetDTO factureGlobaleRejetDTO) {
        if ( factureGlobaleRejetDTO == null ) {
            return null;
        }

        FactureGlobaleRejet factureGlobaleRejet = new FactureGlobaleRejet();

        factureGlobaleRejet.setMotifRejetFacture( motifRejetFactureMapper.toEntity( factureGlobaleRejetDTO.getMotifRejetFacture() ) );
        factureGlobaleRejet.setFactureGlobale( factureGlobaleMapper.toEntity( factureGlobaleRejetDTO.getFactureGlobale() ) );
        factureGlobaleRejet.setId( factureGlobaleRejetDTO.getId() );
        factureGlobaleRejet.setCommentaire( factureGlobaleRejetDTO.getCommentaire() );
        factureGlobaleRejet.setDateRejet( factureGlobaleRejetDTO.getDateRejet() );

        return factureGlobaleRejet;
    }
}
