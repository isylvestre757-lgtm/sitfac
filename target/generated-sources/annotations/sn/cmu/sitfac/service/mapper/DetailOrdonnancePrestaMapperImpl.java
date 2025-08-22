package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.DetailOrdonnancePresta;
import sn.cmu.sitfac.service.dto.DetailOrdonnancePrestaDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class DetailOrdonnancePrestaMapperImpl implements DetailOrdonnancePrestaMapper {

    @Autowired
    private OrdonnanceMapper ordonnanceMapper;

    @Override
    public List<DetailOrdonnancePresta> toEntity(List<DetailOrdonnancePrestaDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailOrdonnancePresta> list = new ArrayList<DetailOrdonnancePresta>( dtoList.size() );
        for ( DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO : dtoList ) {
            list.add( toEntity( detailOrdonnancePrestaDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailOrdonnancePrestaDTO> toDto(List<DetailOrdonnancePresta> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailOrdonnancePrestaDTO> list = new ArrayList<DetailOrdonnancePrestaDTO>( entityList.size() );
        for ( DetailOrdonnancePresta detailOrdonnancePresta : entityList ) {
            list.add( toDto( detailOrdonnancePresta ) );
        }

        return list;
    }

    @Override
    public DetailOrdonnancePrestaDTO toDto(DetailOrdonnancePresta detailOrdonnancePresta) {
        if ( detailOrdonnancePresta == null ) {
            return null;
        }

        DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO = new DetailOrdonnancePrestaDTO();

        detailOrdonnancePrestaDTO.setOrdonnance( ordonnanceMapper.toDto( detailOrdonnancePresta.getOrdonnance() ) );
        detailOrdonnancePrestaDTO.setId( detailOrdonnancePresta.getId() );
        detailOrdonnancePrestaDTO.setPrestationId( detailOrdonnancePresta.getPrestationId() );
        detailOrdonnancePrestaDTO.setMontant( detailOrdonnancePresta.getMontant() );
        detailOrdonnancePrestaDTO.setQuantitePrescrite( detailOrdonnancePresta.getQuantitePrescrite() );
        detailOrdonnancePrestaDTO.setQuantiteFournie( detailOrdonnancePresta.getQuantiteFournie() );

        return detailOrdonnancePrestaDTO;
    }

    @Override
    public DetailOrdonnancePresta toEntity(DetailOrdonnancePrestaDTO detailOrdonnancePrestaDTO) {
        if ( detailOrdonnancePrestaDTO == null ) {
            return null;
        }

        DetailOrdonnancePresta detailOrdonnancePresta = new DetailOrdonnancePresta();

        detailOrdonnancePresta.setOrdonnance( ordonnanceMapper.toEntity( detailOrdonnancePrestaDTO.getOrdonnance() ) );
        detailOrdonnancePresta.setId( detailOrdonnancePrestaDTO.getId() );
        detailOrdonnancePresta.setPrestationId( detailOrdonnancePrestaDTO.getPrestationId() );
        detailOrdonnancePresta.setMontant( detailOrdonnancePrestaDTO.getMontant() );
        detailOrdonnancePresta.setQuantitePrescrite( detailOrdonnancePrestaDTO.getQuantitePrescrite() );
        detailOrdonnancePresta.setQuantiteFournie( detailOrdonnancePrestaDTO.getQuantiteFournie() );

        return detailOrdonnancePresta;
    }
}
