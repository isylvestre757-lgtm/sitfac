package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.DetailOrdonnanceMedic;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceMedicDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class DetailOrdonnanceMedicMapperImpl implements DetailOrdonnanceMedicMapper {

    @Autowired
    private OrdonnanceMapper ordonnanceMapper;

    @Override
    public List<DetailOrdonnanceMedic> toEntity(List<DetailOrdonnanceMedicDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailOrdonnanceMedic> list = new ArrayList<DetailOrdonnanceMedic>( dtoList.size() );
        for ( DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO : dtoList ) {
            list.add( toEntity( detailOrdonnanceMedicDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailOrdonnanceMedicDTO> toDto(List<DetailOrdonnanceMedic> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailOrdonnanceMedicDTO> list = new ArrayList<DetailOrdonnanceMedicDTO>( entityList.size() );
        for ( DetailOrdonnanceMedic detailOrdonnanceMedic : entityList ) {
            list.add( toDto( detailOrdonnanceMedic ) );
        }

        return list;
    }

    @Override
    public DetailOrdonnanceMedicDTO toDto(DetailOrdonnanceMedic detailOrdonnanceMedic) {
        if ( detailOrdonnanceMedic == null ) {
            return null;
        }

        DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO = new DetailOrdonnanceMedicDTO();

        detailOrdonnanceMedicDTO.setOrdonnance( ordonnanceMapper.toDto( detailOrdonnanceMedic.getOrdonnance() ) );
        detailOrdonnanceMedicDTO.setId( detailOrdonnanceMedic.getId() );
        detailOrdonnanceMedicDTO.setMontant( detailOrdonnanceMedic.getMontant() );
        detailOrdonnanceMedicDTO.setMedicamentId( detailOrdonnanceMedic.getMedicamentId() );
        detailOrdonnanceMedicDTO.setQuantitePrescrite( detailOrdonnanceMedic.getQuantitePrescrite() );
        detailOrdonnanceMedicDTO.setQuantiteFournie( detailOrdonnanceMedic.getQuantiteFournie() );
        detailOrdonnanceMedicDTO.setPosologie( detailOrdonnanceMedic.getPosologie() );

        return detailOrdonnanceMedicDTO;
    }

    @Override
    public DetailOrdonnanceMedic toEntity(DetailOrdonnanceMedicDTO detailOrdonnanceMedicDTO) {
        if ( detailOrdonnanceMedicDTO == null ) {
            return null;
        }

        DetailOrdonnanceMedic detailOrdonnanceMedic = new DetailOrdonnanceMedic();

        detailOrdonnanceMedic.setOrdonnance( ordonnanceMapper.toEntity( detailOrdonnanceMedicDTO.getOrdonnance() ) );
        detailOrdonnanceMedic.setId( detailOrdonnanceMedicDTO.getId() );
        detailOrdonnanceMedic.setMontant( detailOrdonnanceMedicDTO.getMontant() );
        detailOrdonnanceMedic.setMedicamentId( detailOrdonnanceMedicDTO.getMedicamentId() );
        detailOrdonnanceMedic.setQuantitePrescrite( detailOrdonnanceMedicDTO.getQuantitePrescrite() );
        detailOrdonnanceMedic.setQuantiteFournie( detailOrdonnanceMedicDTO.getQuantiteFournie() );
        detailOrdonnanceMedic.setPosologie( detailOrdonnanceMedicDTO.getPosologie() );

        return detailOrdonnanceMedic;
    }
}
