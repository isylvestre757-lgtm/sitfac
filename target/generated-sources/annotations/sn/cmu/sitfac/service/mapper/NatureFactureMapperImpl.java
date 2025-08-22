package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.NatureFacture;
import sn.cmu.sitfac.service.dto.NatureFactureDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class NatureFactureMapperImpl implements NatureFactureMapper {

    @Override
    public NatureFacture toEntity(NatureFactureDTO dto) {
        if ( dto == null ) {
            return null;
        }

        NatureFacture natureFacture = new NatureFacture();

        natureFacture.setId( dto.getId() );
        natureFacture.setCode( dto.getCode() );
        natureFacture.setLibelle( dto.getLibelle() );

        return natureFacture;
    }

    @Override
    public NatureFactureDTO toDto(NatureFacture entity) {
        if ( entity == null ) {
            return null;
        }

        NatureFactureDTO natureFactureDTO = new NatureFactureDTO();

        natureFactureDTO.setId( entity.getId() );
        natureFactureDTO.setCode( entity.getCode() );
        natureFactureDTO.setLibelle( entity.getLibelle() );

        return natureFactureDTO;
    }

    @Override
    public List<NatureFacture> toEntity(List<NatureFactureDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<NatureFacture> list = new ArrayList<NatureFacture>( dtoList.size() );
        for ( NatureFactureDTO natureFactureDTO : dtoList ) {
            list.add( toEntity( natureFactureDTO ) );
        }

        return list;
    }

    @Override
    public List<NatureFactureDTO> toDto(List<NatureFacture> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<NatureFactureDTO> list = new ArrayList<NatureFactureDTO>( entityList.size() );
        for ( NatureFacture natureFacture : entityList ) {
            list.add( toDto( natureFacture ) );
        }

        return list;
    }
}
