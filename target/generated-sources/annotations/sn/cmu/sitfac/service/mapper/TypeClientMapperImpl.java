package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.TypeClient;
import sn.cmu.sitfac.service.dto.TypeClientDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class TypeClientMapperImpl implements TypeClientMapper {

    @Override
    public TypeClient toEntity(TypeClientDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TypeClient typeClient = new TypeClient();

        typeClient.setId( dto.getId() );
        typeClient.setCode( dto.getCode() );
        typeClient.setLibelle( dto.getLibelle() );

        return typeClient;
    }

    @Override
    public TypeClientDTO toDto(TypeClient entity) {
        if ( entity == null ) {
            return null;
        }

        TypeClientDTO typeClientDTO = new TypeClientDTO();

        typeClientDTO.setId( entity.getId() );
        typeClientDTO.setCode( entity.getCode() );
        typeClientDTO.setLibelle( entity.getLibelle() );

        return typeClientDTO;
    }

    @Override
    public List<TypeClient> toEntity(List<TypeClientDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TypeClient> list = new ArrayList<TypeClient>( dtoList.size() );
        for ( TypeClientDTO typeClientDTO : dtoList ) {
            list.add( toEntity( typeClientDTO ) );
        }

        return list;
    }

    @Override
    public List<TypeClientDTO> toDto(List<TypeClient> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TypeClientDTO> list = new ArrayList<TypeClientDTO>( entityList.size() );
        for ( TypeClient typeClient : entityList ) {
            list.add( toDto( typeClient ) );
        }

        return list;
    }
}
