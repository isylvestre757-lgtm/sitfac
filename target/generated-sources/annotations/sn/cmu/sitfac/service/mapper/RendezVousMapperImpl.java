package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.RendezVous;
import sn.cmu.sitfac.service.dto.RendezVousDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class RendezVousMapperImpl implements RendezVousMapper {

    @Override
    public RendezVous toEntity(RendezVousDTO dto) {
        if ( dto == null ) {
            return null;
        }

        RendezVous rendezVous = new RendezVous();

        rendezVous.setId( dto.getId() );
        rendezVous.setCode( dto.getCode() );
        rendezVous.setSpecialityCode( dto.getSpecialityCode() );
        rendezVous.setServiceCode( dto.getServiceCode() );
        rendezVous.setRecipientCode( dto.getRecipientCode() );
        rendezVous.setInsuredCode( dto.getInsuredCode() );
        rendezVous.setBeneficiaireCode( dto.getBeneficiaireCode() );
        rendezVous.setPreferredDay( dto.getPreferredDay() );
        rendezVous.setPreferredMoment( dto.getPreferredMoment() );
        rendezVous.setStartTime( dto.getStartTime() );
        rendezVous.setFinishTime( dto.getFinishTime() );
        rendezVous.setStatus( dto.getStatus() );

        return rendezVous;
    }

    @Override
    public RendezVousDTO toDto(RendezVous entity) {
        if ( entity == null ) {
            return null;
        }

        RendezVousDTO rendezVousDTO = new RendezVousDTO();

        rendezVousDTO.setId( entity.getId() );
        rendezVousDTO.setCode( entity.getCode() );
        rendezVousDTO.setSpecialityCode( entity.getSpecialityCode() );
        rendezVousDTO.setServiceCode( entity.getServiceCode() );
        rendezVousDTO.setRecipientCode( entity.getRecipientCode() );
        rendezVousDTO.setInsuredCode( entity.getInsuredCode() );
        rendezVousDTO.setBeneficiaireCode( entity.getBeneficiaireCode() );
        rendezVousDTO.setPreferredDay( entity.getPreferredDay() );
        rendezVousDTO.setPreferredMoment( entity.getPreferredMoment() );
        rendezVousDTO.setStartTime( entity.getStartTime() );
        rendezVousDTO.setFinishTime( entity.getFinishTime() );
        rendezVousDTO.setStatus( entity.getStatus() );

        return rendezVousDTO;
    }

    @Override
    public List<RendezVous> toEntity(List<RendezVousDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<RendezVous> list = new ArrayList<RendezVous>( dtoList.size() );
        for ( RendezVousDTO rendezVousDTO : dtoList ) {
            list.add( toEntity( rendezVousDTO ) );
        }

        return list;
    }

    @Override
    public List<RendezVousDTO> toDto(List<RendezVous> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<RendezVousDTO> list = new ArrayList<RendezVousDTO>( entityList.size() );
        for ( RendezVous rendezVous : entityList ) {
            list.add( toDto( rendezVous ) );
        }

        return list;
    }
}
