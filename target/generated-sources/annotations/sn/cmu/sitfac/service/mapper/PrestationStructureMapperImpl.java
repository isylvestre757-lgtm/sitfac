package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.PrestationStructure;
import sn.cmu.sitfac.service.dto.PrestationStructureDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class PrestationStructureMapperImpl implements PrestationStructureMapper {

    @Override
    public PrestationStructure toEntity(PrestationStructureDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PrestationStructure prestationStructure = new PrestationStructure();

        prestationStructure.setId( dto.getId() );
        prestationStructure.setPrestationId( dto.getPrestationId() );
        prestationStructure.setStructureId( dto.getStructureId() );

        return prestationStructure;
    }

    @Override
    public PrestationStructureDTO toDto(PrestationStructure entity) {
        if ( entity == null ) {
            return null;
        }

        PrestationStructureDTO prestationStructureDTO = new PrestationStructureDTO();

        prestationStructureDTO.setId( entity.getId() );
        prestationStructureDTO.setPrestationId( entity.getPrestationId() );
        prestationStructureDTO.setStructureId( entity.getStructureId() );

        return prestationStructureDTO;
    }

    @Override
    public List<PrestationStructure> toEntity(List<PrestationStructureDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PrestationStructure> list = new ArrayList<PrestationStructure>( dtoList.size() );
        for ( PrestationStructureDTO prestationStructureDTO : dtoList ) {
            list.add( toEntity( prestationStructureDTO ) );
        }

        return list;
    }

    @Override
    public List<PrestationStructureDTO> toDto(List<PrestationStructure> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PrestationStructureDTO> list = new ArrayList<PrestationStructureDTO>( entityList.size() );
        for ( PrestationStructure prestationStructure : entityList ) {
            list.add( toDto( prestationStructure ) );
        }

        return list;
    }
}
