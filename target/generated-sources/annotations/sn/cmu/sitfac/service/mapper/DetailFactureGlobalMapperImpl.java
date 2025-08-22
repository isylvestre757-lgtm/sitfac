package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.DetailFactureGlobal;
import sn.cmu.sitfac.domain.FactureGlobale;
import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.service.dto.DetailFactureGlobalDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class DetailFactureGlobalMapperImpl implements DetailFactureGlobalMapper {

    @Autowired
    private FactureGlobaleMapper factureGlobaleMapper;
    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;

    @Override
    public List<DetailFactureGlobal> toEntity(List<DetailFactureGlobalDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailFactureGlobal> list = new ArrayList<DetailFactureGlobal>( dtoList.size() );
        for ( DetailFactureGlobalDTO detailFactureGlobalDTO : dtoList ) {
            list.add( toEntity( detailFactureGlobalDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailFactureGlobalDTO> toDto(List<DetailFactureGlobal> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailFactureGlobalDTO> list = new ArrayList<DetailFactureGlobalDTO>( entityList.size() );
        for ( DetailFactureGlobal detailFactureGlobal : entityList ) {
            list.add( toDto( detailFactureGlobal ) );
        }

        return list;
    }

    @Override
    public DetailFactureGlobalDTO toDto(DetailFactureGlobal detailFactureGlobal) {
        if ( detailFactureGlobal == null ) {
            return null;
        }

        DetailFactureGlobalDTO detailFactureGlobalDTO = new DetailFactureGlobalDTO();

        Long id = detailFactureGlobalFactureIndividuelId( detailFactureGlobal );
        if ( id != null ) {
            detailFactureGlobalDTO.setFactureIndividuelId( id );
        }
        Long id1 = detailFactureGlobalFactureGlobaleId( detailFactureGlobal );
        if ( id1 != null ) {
            detailFactureGlobalDTO.setFactureGlobaleId( id1 );
        }
        detailFactureGlobalDTO.setId( detailFactureGlobal.getId() );
        detailFactureGlobalDTO.setFactureGlobale( factureGlobaleMapper.toDto( detailFactureGlobal.getFactureGlobale() ) );
        detailFactureGlobalDTO.setFactureIndividuel( factureIndividuelMapper.toDto( detailFactureGlobal.getFactureIndividuel() ) );

        return detailFactureGlobalDTO;
    }

    @Override
    public DetailFactureGlobal toEntity(DetailFactureGlobalDTO detailFactureGlobalDTO) {
        if ( detailFactureGlobalDTO == null ) {
            return null;
        }

        DetailFactureGlobal detailFactureGlobal = new DetailFactureGlobal();

        detailFactureGlobal.setFactureIndividuel( factureIndividuelMapper.fromId( detailFactureGlobalDTO.getFactureIndividuelId() ) );
        detailFactureGlobal.setFactureGlobale( factureGlobaleMapper.fromId( detailFactureGlobalDTO.getFactureGlobaleId() ) );
        detailFactureGlobal.setId( detailFactureGlobalDTO.getId() );

        return detailFactureGlobal;
    }

    private Long detailFactureGlobalFactureIndividuelId(DetailFactureGlobal detailFactureGlobal) {
        if ( detailFactureGlobal == null ) {
            return null;
        }
        FactureIndividuel factureIndividuel = detailFactureGlobal.getFactureIndividuel();
        if ( factureIndividuel == null ) {
            return null;
        }
        Long id = factureIndividuel.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }

    private Long detailFactureGlobalFactureGlobaleId(DetailFactureGlobal detailFactureGlobal) {
        if ( detailFactureGlobal == null ) {
            return null;
        }
        FactureGlobale factureGlobale = detailFactureGlobal.getFactureGlobale();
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
