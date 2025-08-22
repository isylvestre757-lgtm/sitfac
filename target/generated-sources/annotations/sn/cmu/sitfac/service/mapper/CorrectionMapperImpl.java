package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.Correction;
import sn.cmu.sitfac.service.dto.CorrectionDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class CorrectionMapperImpl implements CorrectionMapper {

    @Override
    public Correction toEntity(CorrectionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Correction correction = new Correction();

        correction.setId( dto.getId() );
        correction.setFactureGlobaleId( dto.getFactureGlobaleId() );
        correction.setFactureIndividuelId( dto.getFactureIndividuelId() );
        correction.setNouvelleFactureIndivId( dto.getNouvelleFactureIndivId() );
        correction.setUserInsert( dto.getUserInsert() );
        correction.setDateInsert( dto.getDateInsert() );

        return correction;
    }

    @Override
    public CorrectionDTO toDto(Correction entity) {
        if ( entity == null ) {
            return null;
        }

        CorrectionDTO correctionDTO = new CorrectionDTO();

        correctionDTO.setId( entity.getId() );
        correctionDTO.setFactureGlobaleId( entity.getFactureGlobaleId() );
        correctionDTO.setFactureIndividuelId( entity.getFactureIndividuelId() );
        correctionDTO.setNouvelleFactureIndivId( entity.getNouvelleFactureIndivId() );
        correctionDTO.setUserInsert( entity.getUserInsert() );
        correctionDTO.setDateInsert( entity.getDateInsert() );

        return correctionDTO;
    }

    @Override
    public List<Correction> toEntity(List<CorrectionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Correction> list = new ArrayList<Correction>( dtoList.size() );
        for ( CorrectionDTO correctionDTO : dtoList ) {
            list.add( toEntity( correctionDTO ) );
        }

        return list;
    }

    @Override
    public List<CorrectionDTO> toDto(List<Correction> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<CorrectionDTO> list = new ArrayList<CorrectionDTO>( entityList.size() );
        for ( Correction correction : entityList ) {
            list.add( toDto( correction ) );
        }

        return list;
    }
}
