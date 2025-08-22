package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.TarifPrestaStructure;
import sn.cmu.sitfac.service.dto.TarifPrestaStructureDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class TarifPrestaStructureMapperImpl implements TarifPrestaStructureMapper {

    @Override
    public TarifPrestaStructure toEntity(TarifPrestaStructureDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TarifPrestaStructure tarifPrestaStructure = new TarifPrestaStructure();

        tarifPrestaStructure.setId( dto.getId() );
        tarifPrestaStructure.setMontant( dto.getMontant() );
        tarifPrestaStructure.setPrestation_id( dto.getPrestation_id() );
        tarifPrestaStructure.setDate_creation( dto.getDate_creation() );
        tarifPrestaStructure.setId_user_insert( dto.getId_user_insert() );
        tarifPrestaStructure.setDate_last_update( dto.getDate_last_update() );
        tarifPrestaStructure.setId_last_user_update( dto.getId_last_user_update() );
        tarifPrestaStructure.setStructure_id( dto.getStructure_id() );

        return tarifPrestaStructure;
    }

    @Override
    public TarifPrestaStructureDTO toDto(TarifPrestaStructure entity) {
        if ( entity == null ) {
            return null;
        }

        TarifPrestaStructureDTO tarifPrestaStructureDTO = new TarifPrestaStructureDTO();

        tarifPrestaStructureDTO.setId( entity.getId() );
        tarifPrestaStructureDTO.setDate_creation( entity.getDate_creation() );
        tarifPrestaStructureDTO.setId_user_insert( entity.getId_user_insert() );
        tarifPrestaStructureDTO.setDate_last_update( entity.getDate_last_update() );
        tarifPrestaStructureDTO.setId_last_user_update( entity.getId_last_user_update() );
        tarifPrestaStructureDTO.setStructure_id( entity.getStructure_id() );
        tarifPrestaStructureDTO.setPrestation_id( entity.getPrestation_id() );
        tarifPrestaStructureDTO.setMontant( entity.getMontant() );

        return tarifPrestaStructureDTO;
    }

    @Override
    public List<TarifPrestaStructure> toEntity(List<TarifPrestaStructureDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TarifPrestaStructure> list = new ArrayList<TarifPrestaStructure>( dtoList.size() );
        for ( TarifPrestaStructureDTO tarifPrestaStructureDTO : dtoList ) {
            list.add( toEntity( tarifPrestaStructureDTO ) );
        }

        return list;
    }

    @Override
    public List<TarifPrestaStructureDTO> toDto(List<TarifPrestaStructure> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TarifPrestaStructureDTO> list = new ArrayList<TarifPrestaStructureDTO>( entityList.size() );
        for ( TarifPrestaStructure tarifPrestaStructure : entityList ) {
            list.add( toDto( tarifPrestaStructure ) );
        }

        return list;
    }
}
