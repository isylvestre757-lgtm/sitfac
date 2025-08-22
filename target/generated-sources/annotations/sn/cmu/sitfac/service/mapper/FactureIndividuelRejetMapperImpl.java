package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.FactureIndividuelRejet;
import sn.cmu.sitfac.service.dto.FactureIndividuelRejetDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class FactureIndividuelRejetMapperImpl implements FactureIndividuelRejetMapper {

    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;
    @Autowired
    private MotifRejetFactureMapper motifRejetFactureMapper;

    @Override
    public List<FactureIndividuelRejet> toEntity(List<FactureIndividuelRejetDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<FactureIndividuelRejet> list = new ArrayList<FactureIndividuelRejet>( dtoList.size() );
        for ( FactureIndividuelRejetDTO factureIndividuelRejetDTO : dtoList ) {
            list.add( toEntity( factureIndividuelRejetDTO ) );
        }

        return list;
    }

    @Override
    public List<FactureIndividuelRejetDTO> toDto(List<FactureIndividuelRejet> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<FactureIndividuelRejetDTO> list = new ArrayList<FactureIndividuelRejetDTO>( entityList.size() );
        for ( FactureIndividuelRejet factureIndividuelRejet : entityList ) {
            list.add( toDto( factureIndividuelRejet ) );
        }

        return list;
    }

    @Override
    public FactureIndividuelRejetDTO toDto(FactureIndividuelRejet factureIndividuelRejet) {
        if ( factureIndividuelRejet == null ) {
            return null;
        }

        FactureIndividuelRejetDTO factureIndividuelRejetDTO = new FactureIndividuelRejetDTO();

        factureIndividuelRejetDTO.setMotifRejetFacture( motifRejetFactureMapper.toDto( factureIndividuelRejet.getMotifRejetFacture() ) );
        factureIndividuelRejetDTO.setFactureIndividuel( factureIndividuelMapper.toDto( factureIndividuelRejet.getFactureIndividuel() ) );
        factureIndividuelRejetDTO.setId( factureIndividuelRejet.getId() );
        factureIndividuelRejetDTO.setCommentaire( factureIndividuelRejet.getCommentaire() );
        factureIndividuelRejetDTO.setDateRejet( factureIndividuelRejet.getDateRejet() );

        return factureIndividuelRejetDTO;
    }

    @Override
    public FactureIndividuelRejet toEntity(FactureIndividuelRejetDTO factureIndividuelRejetDTO) {
        if ( factureIndividuelRejetDTO == null ) {
            return null;
        }

        FactureIndividuelRejet factureIndividuelRejet = new FactureIndividuelRejet();

        factureIndividuelRejet.setMotifRejetFacture( motifRejetFactureMapper.toEntity( factureIndividuelRejetDTO.getMotifRejetFacture() ) );
        factureIndividuelRejet.setFactureIndividuel( factureIndividuelMapper.toEntity( factureIndividuelRejetDTO.getFactureIndividuel() ) );
        factureIndividuelRejet.setId( factureIndividuelRejetDTO.getId() );
        factureIndividuelRejet.setCommentaire( factureIndividuelRejetDTO.getCommentaire() );
        factureIndividuelRejet.setDateRejet( factureIndividuelRejetDTO.getDateRejet() );

        return factureIndividuelRejet;
    }
}
