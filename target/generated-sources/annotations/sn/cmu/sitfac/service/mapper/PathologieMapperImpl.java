package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.Pathologie;
import sn.cmu.sitfac.service.dto.PathologieDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class PathologieMapperImpl implements PathologieMapper {

    @Override
    public Pathologie toEntity(PathologieDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Pathologie pathologie = new Pathologie();

        pathologie.setId( dto.getId() );
        pathologie.setCode( dto.getCode() );
        pathologie.setLibelle( dto.getLibelle() );

        return pathologie;
    }

    @Override
    public PathologieDTO toDto(Pathologie entity) {
        if ( entity == null ) {
            return null;
        }

        PathologieDTO pathologieDTO = new PathologieDTO();

        pathologieDTO.setId( entity.getId() );
        pathologieDTO.setCode( entity.getCode() );
        pathologieDTO.setLibelle( entity.getLibelle() );

        return pathologieDTO;
    }

    @Override
    public List<Pathologie> toEntity(List<PathologieDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Pathologie> list = new ArrayList<Pathologie>( dtoList.size() );
        for ( PathologieDTO pathologieDTO : dtoList ) {
            list.add( toEntity( pathologieDTO ) );
        }

        return list;
    }

    @Override
    public List<PathologieDTO> toDto(List<Pathologie> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PathologieDTO> list = new ArrayList<PathologieDTO>( entityList.size() );
        for ( Pathologie pathologie : entityList ) {
            list.add( toDto( pathologie ) );
        }

        return list;
    }
}
