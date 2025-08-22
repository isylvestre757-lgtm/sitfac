package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.Services;
import sn.cmu.sitfac.service.dto.ServicesDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class ServicesMapperImpl implements ServicesMapper {

    @Override
    public Services toEntity(ServicesDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Services services = new Services();

        services.setId( dto.getId() );
        services.setCode( dto.getCode() );
        services.setLibelle( dto.getLibelle() );
        services.setEtat( dto.getEtat() );
        services.setDate_creation( dto.getDate_creation() );
        services.setId_user_insert( dto.getId_user_insert() );
        services.setDate_last_update( dto.getDate_last_update() );
        services.setId_last_user_update( dto.getId_last_user_update() );
        services.setStructure_id( dto.getStructure_id() );

        return services;
    }

    @Override
    public ServicesDTO toDto(Services entity) {
        if ( entity == null ) {
            return null;
        }

        ServicesDTO servicesDTO = new ServicesDTO();

        servicesDTO.setId( entity.getId() );
        servicesDTO.setCode( entity.getCode() );
        servicesDTO.setLibelle( entity.getLibelle() );
        servicesDTO.setEtat( entity.getEtat() );
        servicesDTO.setDate_creation( entity.getDate_creation() );
        servicesDTO.setId_user_insert( entity.getId_user_insert() );
        servicesDTO.setDate_last_update( entity.getDate_last_update() );
        servicesDTO.setId_last_user_update( entity.getId_last_user_update() );
        servicesDTO.setStructure_id( entity.getStructure_id() );

        return servicesDTO;
    }

    @Override
    public List<Services> toEntity(List<ServicesDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Services> list = new ArrayList<Services>( dtoList.size() );
        for ( ServicesDTO servicesDTO : dtoList ) {
            list.add( toEntity( servicesDTO ) );
        }

        return list;
    }

    @Override
    public List<ServicesDTO> toDto(List<Services> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ServicesDTO> list = new ArrayList<ServicesDTO>( entityList.size() );
        for ( Services services : entityList ) {
            list.add( toDto( services ) );
        }

        return list;
    }
}
