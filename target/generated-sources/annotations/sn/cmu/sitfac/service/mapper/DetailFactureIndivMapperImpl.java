package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.DetailFactureIndiv;
import sn.cmu.sitfac.service.dto.DetailFactureIndivDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class DetailFactureIndivMapperImpl implements DetailFactureIndivMapper {

    @Override
    public DetailFactureIndiv toEntity(DetailFactureIndivDTO dto) {
        if ( dto == null ) {
            return null;
        }

        DetailFactureIndiv detailFactureIndiv = new DetailFactureIndiv();

        detailFactureIndiv.setId( dto.getId() );
        detailFactureIndiv.setAccompagnantNom( dto.getAccompagnantNom() );
        detailFactureIndiv.setAccompagnantPrenom( dto.getAccompagnantPrenom() );
        detailFactureIndiv.setAccompagnantCni( dto.getAccompagnantCni() );
        detailFactureIndiv.setAccompagnantRelation( dto.getAccompagnantRelation() );
        detailFactureIndiv.setAccompagnantTel( dto.getAccompagnantTel() );

        return detailFactureIndiv;
    }

    @Override
    public DetailFactureIndivDTO toDto(DetailFactureIndiv entity) {
        if ( entity == null ) {
            return null;
        }

        DetailFactureIndivDTO detailFactureIndivDTO = new DetailFactureIndivDTO();

        detailFactureIndivDTO.setId( entity.getId() );
        detailFactureIndivDTO.setAccompagnantNom( entity.getAccompagnantNom() );
        detailFactureIndivDTO.setAccompagnantPrenom( entity.getAccompagnantPrenom() );
        detailFactureIndivDTO.setAccompagnantCni( entity.getAccompagnantCni() );
        detailFactureIndivDTO.setAccompagnantRelation( entity.getAccompagnantRelation() );
        detailFactureIndivDTO.setAccompagnantTel( entity.getAccompagnantTel() );

        return detailFactureIndivDTO;
    }

    @Override
    public List<DetailFactureIndiv> toEntity(List<DetailFactureIndivDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailFactureIndiv> list = new ArrayList<DetailFactureIndiv>( dtoList.size() );
        for ( DetailFactureIndivDTO detailFactureIndivDTO : dtoList ) {
            list.add( toEntity( detailFactureIndivDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailFactureIndivDTO> toDto(List<DetailFactureIndiv> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailFactureIndivDTO> list = new ArrayList<DetailFactureIndivDTO>( entityList.size() );
        for ( DetailFactureIndiv detailFactureIndiv : entityList ) {
            list.add( toDto( detailFactureIndiv ) );
        }

        return list;
    }
}
