package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.OrdonnanceTraitement;
import sn.cmu.sitfac.service.dto.OrdonnanceTraitementDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class OrdonnanceTraitementMapperImpl implements OrdonnanceTraitementMapper {

    @Autowired
    private OrdonnanceMapper ordonnanceMapper;

    @Override
    public List<OrdonnanceTraitement> toEntity(List<OrdonnanceTraitementDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<OrdonnanceTraitement> list = new ArrayList<OrdonnanceTraitement>( dtoList.size() );
        for ( OrdonnanceTraitementDTO ordonnanceTraitementDTO : dtoList ) {
            list.add( toEntity( ordonnanceTraitementDTO ) );
        }

        return list;
    }

    @Override
    public List<OrdonnanceTraitementDTO> toDto(List<OrdonnanceTraitement> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<OrdonnanceTraitementDTO> list = new ArrayList<OrdonnanceTraitementDTO>( entityList.size() );
        for ( OrdonnanceTraitement ordonnanceTraitement : entityList ) {
            list.add( toDto( ordonnanceTraitement ) );
        }

        return list;
    }

    @Override
    public OrdonnanceTraitementDTO toDto(OrdonnanceTraitement ordonnanceTraitement) {
        if ( ordonnanceTraitement == null ) {
            return null;
        }

        OrdonnanceTraitementDTO ordonnanceTraitementDTO = new OrdonnanceTraitementDTO();

        ordonnanceTraitementDTO.setOrdonnance( ordonnanceMapper.toDto( ordonnanceTraitement.getOrdonnance() ) );
        ordonnanceTraitementDTO.setId( ordonnanceTraitement.getId() );
        ordonnanceTraitementDTO.setPrestataireId( ordonnanceTraitement.getPrestataireId() );
        ordonnanceTraitementDTO.setPrix( ordonnanceTraitement.getPrix() );
        ordonnanceTraitementDTO.setUserInsertId( ordonnanceTraitement.getUserInsertId() );
        ordonnanceTraitementDTO.setTaux( ordonnanceTraitement.getTaux() );
        ordonnanceTraitementDTO.setTicketModerateur( ordonnanceTraitement.getTicketModerateur() );
        ordonnanceTraitementDTO.setTiersPayant( ordonnanceTraitement.getTiersPayant() );
        ordonnanceTraitementDTO.setQuantiteFournie( ordonnanceTraitement.getQuantiteFournie() );
        ordonnanceTraitementDTO.setDateTraitement( ordonnanceTraitement.getDateTraitement() );
        ordonnanceTraitementDTO.setPrestationMedicamentId( ordonnanceTraitement.getPrestationMedicamentId() );
        ordonnanceTraitementDTO.setAssureurId( ordonnanceTraitement.getAssureurId() );

        return ordonnanceTraitementDTO;
    }

    @Override
    public OrdonnanceTraitement toEntity(OrdonnanceTraitementDTO ordonnanceTraitementDTO) {
        if ( ordonnanceTraitementDTO == null ) {
            return null;
        }

        OrdonnanceTraitement ordonnanceTraitement = new OrdonnanceTraitement();

        ordonnanceTraitement.setOrdonnance( ordonnanceMapper.toEntity( ordonnanceTraitementDTO.getOrdonnance() ) );
        ordonnanceTraitement.setId( ordonnanceTraitementDTO.getId() );
        ordonnanceTraitement.setPrestataireId( ordonnanceTraitementDTO.getPrestataireId() );
        ordonnanceTraitement.setPrix( ordonnanceTraitementDTO.getPrix() );
        ordonnanceTraitement.setUserInsertId( ordonnanceTraitementDTO.getUserInsertId() );
        ordonnanceTraitement.setTaux( ordonnanceTraitementDTO.getTaux() );
        ordonnanceTraitement.setTicketModerateur( ordonnanceTraitementDTO.getTicketModerateur() );
        ordonnanceTraitement.setTiersPayant( ordonnanceTraitementDTO.getTiersPayant() );
        ordonnanceTraitement.setQuantiteFournie( ordonnanceTraitementDTO.getQuantiteFournie() );
        ordonnanceTraitement.setDateTraitement( ordonnanceTraitementDTO.getDateTraitement() );
        ordonnanceTraitement.setPrestationMedicamentId( ordonnanceTraitementDTO.getPrestationMedicamentId() );
        ordonnanceTraitement.setAssureurId( ordonnanceTraitementDTO.getAssureurId() );

        return ordonnanceTraitement;
    }
}
