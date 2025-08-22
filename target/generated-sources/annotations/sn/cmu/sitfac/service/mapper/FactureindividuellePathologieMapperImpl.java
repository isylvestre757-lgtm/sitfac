package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.domain.FactureindividuellePathologie;
import sn.cmu.sitfac.domain.Pathologie;
import sn.cmu.sitfac.service.dto.FactureindividuellePathologieDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class FactureindividuellePathologieMapperImpl implements FactureindividuellePathologieMapper {

    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;
    @Autowired
    private PathologieMapper pathologieMapper;

    @Override
    public List<FactureindividuellePathologie> toEntity(List<FactureindividuellePathologieDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<FactureindividuellePathologie> list = new ArrayList<FactureindividuellePathologie>( dtoList.size() );
        for ( FactureindividuellePathologieDTO factureindividuellePathologieDTO : dtoList ) {
            list.add( toEntity( factureindividuellePathologieDTO ) );
        }

        return list;
    }

    @Override
    public List<FactureindividuellePathologieDTO> toDto(List<FactureindividuellePathologie> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<FactureindividuellePathologieDTO> list = new ArrayList<FactureindividuellePathologieDTO>( entityList.size() );
        for ( FactureindividuellePathologie factureindividuellePathologie : entityList ) {
            list.add( toDto( factureindividuellePathologie ) );
        }

        return list;
    }

    @Override
    public FactureindividuellePathologieDTO toDto(FactureindividuellePathologie factureindividuellePathologie) {
        if ( factureindividuellePathologie == null ) {
            return null;
        }

        FactureindividuellePathologieDTO factureindividuellePathologieDTO = new FactureindividuellePathologieDTO();

        Long id = factureindividuellePathologieFactureIndividuelId( factureindividuellePathologie );
        if ( id != null ) {
            factureindividuellePathologieDTO.setFactureIndividuelId( id );
        }
        Long id1 = factureindividuellePathologiePathologieId( factureindividuellePathologie );
        if ( id1 != null ) {
            factureindividuellePathologieDTO.setPathologieId( id1 );
        }
        factureindividuellePathologieDTO.setId( factureindividuellePathologie.getId() );

        return factureindividuellePathologieDTO;
    }

    @Override
    public FactureindividuellePathologie toEntity(FactureindividuellePathologieDTO factureindividuellePathologieDTO) {
        if ( factureindividuellePathologieDTO == null ) {
            return null;
        }

        FactureindividuellePathologie factureindividuellePathologie = new FactureindividuellePathologie();

        factureindividuellePathologie.setFactureIndividuel( factureIndividuelMapper.fromId( factureindividuellePathologieDTO.getFactureIndividuelId() ) );
        factureindividuellePathologie.setPathologie( pathologieMapper.fromId( factureindividuellePathologieDTO.getPathologieId() ) );
        factureindividuellePathologie.setId( factureindividuellePathologieDTO.getId() );

        return factureindividuellePathologie;
    }

    private Long factureindividuellePathologieFactureIndividuelId(FactureindividuellePathologie factureindividuellePathologie) {
        if ( factureindividuellePathologie == null ) {
            return null;
        }
        FactureIndividuel factureIndividuel = factureindividuellePathologie.getFactureIndividuel();
        if ( factureIndividuel == null ) {
            return null;
        }
        Long id = factureIndividuel.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long factureindividuellePathologiePathologieId(FactureindividuellePathologie factureindividuellePathologie) {
        if ( factureindividuellePathologie == null ) {
            return null;
        }
        Pathologie pathologie = factureindividuellePathologie.getPathologie();
        if ( pathologie == null ) {
            return null;
        }
        Long id = pathologie.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
