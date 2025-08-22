package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.DetailFactureIndivForfait;
import sn.cmu.sitfac.service.dto.DetailFactureIndivForfaitDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class DetailFactureIndivForfaitMapperImpl implements DetailFactureIndivForfaitMapper {

    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;

    @Override
    public DetailFactureIndivForfaitDTO toDto(DetailFactureIndivForfait entity) {
        if ( entity == null ) {
            return null;
        }

        DetailFactureIndivForfaitDTO detailFactureIndivForfaitDTO = new DetailFactureIndivForfaitDTO();

        detailFactureIndivForfaitDTO.setId( entity.getId() );
        detailFactureIndivForfaitDTO.setMontant( entity.getMontant() );
        detailFactureIndivForfaitDTO.setTauxCouverture( entity.getTauxCouverture() );
        detailFactureIndivForfaitDTO.setForfaitId( entity.getForfaitId() );
        detailFactureIndivForfaitDTO.setFactureIndividuel( factureIndividuelMapper.toDto( entity.getFactureIndividuel() ) );

        return detailFactureIndivForfaitDTO;
    }

    @Override
    public List<DetailFactureIndivForfait> toEntity(List<DetailFactureIndivForfaitDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailFactureIndivForfait> list = new ArrayList<DetailFactureIndivForfait>( dtoList.size() );
        for ( DetailFactureIndivForfaitDTO detailFactureIndivForfaitDTO : dtoList ) {
            list.add( toEntity( detailFactureIndivForfaitDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailFactureIndivForfaitDTO> toDto(List<DetailFactureIndivForfait> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailFactureIndivForfaitDTO> list = new ArrayList<DetailFactureIndivForfaitDTO>( entityList.size() );
        for ( DetailFactureIndivForfait detailFactureIndivForfait : entityList ) {
            list.add( toDto( detailFactureIndivForfait ) );
        }

        return list;
    }

    @Override
    public DetailFactureIndivForfaitDTO toDto(DetailFactureIndivForfaitDTO detailFactureIndivForfaitDTO) {
        if ( detailFactureIndivForfaitDTO == null ) {
            return null;
        }

        DetailFactureIndivForfaitDTO detailFactureIndivForfaitDTO1 = new DetailFactureIndivForfaitDTO();

        detailFactureIndivForfaitDTO1.setFactureIndividuel( detailFactureIndivForfaitDTO.getFactureIndividuel() );
        detailFactureIndivForfaitDTO1.setId( detailFactureIndivForfaitDTO.getId() );
        detailFactureIndivForfaitDTO1.setMontant( detailFactureIndivForfaitDTO.getMontant() );
        detailFactureIndivForfaitDTO1.setQuantite( detailFactureIndivForfaitDTO.getQuantite() );
        detailFactureIndivForfaitDTO1.setTauxCouverture( detailFactureIndivForfaitDTO.getTauxCouverture() );
        detailFactureIndivForfaitDTO1.setForfaitId( detailFactureIndivForfaitDTO.getForfaitId() );
        detailFactureIndivForfaitDTO1.setForfait( detailFactureIndivForfaitDTO.getForfait() );
        detailFactureIndivForfaitDTO1.setProvenance( detailFactureIndivForfaitDTO.getProvenance() );

        return detailFactureIndivForfaitDTO1;
    }

    @Override
    public DetailFactureIndivForfait toEntity(DetailFactureIndivForfaitDTO detailFactureIndivForfaitDTO) {
        if ( detailFactureIndivForfaitDTO == null ) {
            return null;
        }

        DetailFactureIndivForfait detailFactureIndivForfait = new DetailFactureIndivForfait();

        detailFactureIndivForfait.setFactureIndividuel( factureIndividuelMapper.toEntity( detailFactureIndivForfaitDTO.getFactureIndividuel() ) );
        detailFactureIndivForfait.setId( detailFactureIndivForfaitDTO.getId() );
        detailFactureIndivForfait.setMontant( detailFactureIndivForfaitDTO.getMontant() );
        detailFactureIndivForfait.setTauxCouverture( detailFactureIndivForfaitDTO.getTauxCouverture() );
        detailFactureIndivForfait.setForfaitId( detailFactureIndivForfaitDTO.getForfaitId() );

        return detailFactureIndivForfait;
    }
}
