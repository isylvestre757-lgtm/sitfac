package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.DetailOrdonnance;
import sn.cmu.sitfac.service.dto.DetailOrdonnanceDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class DetailOrdonnanceMapperImpl implements DetailOrdonnanceMapper {

    @Autowired
    private OrdonnanceMapper ordonnanceMapper;
    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;

    @Override
    public List<DetailOrdonnance> toEntity(List<DetailOrdonnanceDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailOrdonnance> list = new ArrayList<DetailOrdonnance>( dtoList.size() );
        for ( DetailOrdonnanceDTO detailOrdonnanceDTO : dtoList ) {
            list.add( toEntity( detailOrdonnanceDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailOrdonnanceDTO> toDto(List<DetailOrdonnance> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailOrdonnanceDTO> list = new ArrayList<DetailOrdonnanceDTO>( entityList.size() );
        for ( DetailOrdonnance detailOrdonnance : entityList ) {
            list.add( toDto( detailOrdonnance ) );
        }

        return list;
    }

    @Override
    public DetailOrdonnanceDTO toDto(DetailOrdonnance detailOrdonnance) {
        if ( detailOrdonnance == null ) {
            return null;
        }

        DetailOrdonnanceDTO detailOrdonnanceDTO = new DetailOrdonnanceDTO();

        detailOrdonnanceDTO.setFactureIndividuel( factureIndividuelMapper.toDto( detailOrdonnance.getFactureIndividuel() ) );
        detailOrdonnanceDTO.setOrdonnance( ordonnanceMapper.toDto( detailOrdonnance.getOrdonnance() ) );
        detailOrdonnanceDTO.setId( detailOrdonnance.getId() );

        return detailOrdonnanceDTO;
    }

    @Override
    public DetailOrdonnance toEntity(DetailOrdonnanceDTO detailOrdonnanceDTO) {
        if ( detailOrdonnanceDTO == null ) {
            return null;
        }

        DetailOrdonnance detailOrdonnance = new DetailOrdonnance();

        detailOrdonnance.setFactureIndividuel( factureIndividuelMapper.toEntity( detailOrdonnanceDTO.getFactureIndividuel() ) );
        detailOrdonnance.setOrdonnance( ordonnanceMapper.toEntity( detailOrdonnanceDTO.getOrdonnance() ) );
        detailOrdonnance.setId( detailOrdonnanceDTO.getId() );

        return detailOrdonnance;
    }
}
