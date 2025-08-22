package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.MotifRejetFacture;
import sn.cmu.sitfac.service.dto.MotifRejetFactureDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class MotifRejetFactureMapperImpl implements MotifRejetFactureMapper {

    @Override
    public MotifRejetFacture toEntity(MotifRejetFactureDTO dto) {
        if ( dto == null ) {
            return null;
        }

        MotifRejetFacture motifRejetFacture = new MotifRejetFacture();

        motifRejetFacture.setId( dto.getId() );
        motifRejetFacture.setCode( dto.getCode() );
        motifRejetFacture.setLibelle( dto.getLibelle() );

        return motifRejetFacture;
    }

    @Override
    public MotifRejetFactureDTO toDto(MotifRejetFacture entity) {
        if ( entity == null ) {
            return null;
        }

        MotifRejetFactureDTO motifRejetFactureDTO = new MotifRejetFactureDTO();

        motifRejetFactureDTO.setId( entity.getId() );
        motifRejetFactureDTO.setCode( entity.getCode() );
        motifRejetFactureDTO.setLibelle( entity.getLibelle() );

        return motifRejetFactureDTO;
    }

    @Override
    public List<MotifRejetFacture> toEntity(List<MotifRejetFactureDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<MotifRejetFacture> list = new ArrayList<MotifRejetFacture>( dtoList.size() );
        for ( MotifRejetFactureDTO motifRejetFactureDTO : dtoList ) {
            list.add( toEntity( motifRejetFactureDTO ) );
        }

        return list;
    }

    @Override
    public List<MotifRejetFactureDTO> toDto(List<MotifRejetFacture> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<MotifRejetFactureDTO> list = new ArrayList<MotifRejetFactureDTO>( entityList.size() );
        for ( MotifRejetFacture motifRejetFacture : entityList ) {
            list.add( toDto( motifRejetFacture ) );
        }

        return list;
    }
}
