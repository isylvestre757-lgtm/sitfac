package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.Ordonnance;
import sn.cmu.sitfac.service.dto.OrdonnanceDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class OrdonnanceMapperImpl implements OrdonnanceMapper {

    @Override
    public Ordonnance toEntity(OrdonnanceDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Ordonnance ordonnance = new Ordonnance();

        ordonnance.setId( dto.getId() );
        ordonnance.setPersonnePhysiqueId( dto.getPersonnePhysiqueId() );
        ordonnance.setPrestataireId( dto.getPrestataireId() );
        ordonnance.setNumero( dto.getNumero() );
        ordonnance.setNatureOrdonnance( dto.getNatureOrdonnance() );
        ordonnance.setUserInsertId( dto.getUserInsertId() );
        ordonnance.setUserUpdateId( dto.getUserUpdateId() );
        ordonnance.setEtat( dto.getEtat() );
        ordonnance.setDateDelivrance( dto.getDateDelivrance() );
        ordonnance.setDateLastUpdate( dto.getDateLastUpdate() );

        return ordonnance;
    }

    @Override
    public OrdonnanceDTO toDto(Ordonnance entity) {
        if ( entity == null ) {
            return null;
        }

        OrdonnanceDTO ordonnanceDTO = new OrdonnanceDTO();

        ordonnanceDTO.setId( entity.getId() );
        ordonnanceDTO.setPersonnePhysiqueId( entity.getPersonnePhysiqueId() );
        ordonnanceDTO.setPrestataireId( entity.getPrestataireId() );
        ordonnanceDTO.setNumero( entity.getNumero() );
        ordonnanceDTO.setNatureOrdonnance( entity.getNatureOrdonnance() );
        ordonnanceDTO.setUserInsertId( entity.getUserInsertId() );
        ordonnanceDTO.setUserUpdateId( entity.getUserUpdateId() );
        ordonnanceDTO.setEtat( entity.getEtat() );
        ordonnanceDTO.setDateDelivrance( entity.getDateDelivrance() );
        ordonnanceDTO.setDateLastUpdate( entity.getDateLastUpdate() );

        return ordonnanceDTO;
    }

    @Override
    public List<Ordonnance> toEntity(List<OrdonnanceDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Ordonnance> list = new ArrayList<Ordonnance>( dtoList.size() );
        for ( OrdonnanceDTO ordonnanceDTO : dtoList ) {
            list.add( toEntity( ordonnanceDTO ) );
        }

        return list;
    }

    @Override
    public List<OrdonnanceDTO> toDto(List<Ordonnance> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<OrdonnanceDTO> list = new ArrayList<OrdonnanceDTO>( entityList.size() );
        for ( Ordonnance ordonnance : entityList ) {
            list.add( toDto( ordonnance ) );
        }

        return list;
    }
}
