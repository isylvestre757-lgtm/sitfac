package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.DetailFactureIndivPresta;
import sn.cmu.sitfac.service.dto.DetailFactureIndivPrestaDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class DetailFactureIndivPrestaMapperImpl implements DetailFactureIndivPrestaMapper {

    @Autowired
    private FactureIndividuelMapper factureIndividuelMapper;

    @Override
    public DetailFactureIndivPrestaDTO toDto(DetailFactureIndivPresta entity) {
        if ( entity == null ) {
            return null;
        }

        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO = new DetailFactureIndivPrestaDTO();

        detailFactureIndivPrestaDTO.setId( entity.getId() );
        detailFactureIndivPrestaDTO.setMontant( entity.getMontant() );
        detailFactureIndivPrestaDTO.setQuantite( entity.getQuantite() );
        detailFactureIndivPrestaDTO.setMesure( entity.getMesure() );
        detailFactureIndivPrestaDTO.setTauxCouverture( entity.getTauxCouverture() );
        detailFactureIndivPrestaDTO.setPrestationId( entity.getPrestationId() );
        detailFactureIndivPrestaDTO.setFactureIndividuel( factureIndividuelMapper.toDto( entity.getFactureIndividuel() ) );

        return detailFactureIndivPrestaDTO;
    }

    @Override
    public List<DetailFactureIndivPresta> toEntity(List<DetailFactureIndivPrestaDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<DetailFactureIndivPresta> list = new ArrayList<DetailFactureIndivPresta>( dtoList.size() );
        for ( DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO : dtoList ) {
            list.add( toEntity( detailFactureIndivPrestaDTO ) );
        }

        return list;
    }

    @Override
    public List<DetailFactureIndivPrestaDTO> toDto(List<DetailFactureIndivPresta> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<DetailFactureIndivPrestaDTO> list = new ArrayList<DetailFactureIndivPrestaDTO>( entityList.size() );
        for ( DetailFactureIndivPresta detailFactureIndivPresta : entityList ) {
            list.add( toDto( detailFactureIndivPresta ) );
        }

        return list;
    }

    @Override
    public DetailFactureIndivPrestaDTO toDto(DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO) {
        if ( detailFactureIndivPrestaDTO == null ) {
            return null;
        }

        DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO1 = new DetailFactureIndivPrestaDTO();

        detailFactureIndivPrestaDTO1.setFactureIndividuel( detailFactureIndivPrestaDTO.getFactureIndividuel() );
        detailFactureIndivPrestaDTO1.setId( detailFactureIndivPrestaDTO.getId() );
        detailFactureIndivPrestaDTO1.setMontant( detailFactureIndivPrestaDTO.getMontant() );
        detailFactureIndivPrestaDTO1.setQuantite( detailFactureIndivPrestaDTO.getQuantite() );
        detailFactureIndivPrestaDTO1.setMesure( detailFactureIndivPrestaDTO.getMesure() );
        detailFactureIndivPrestaDTO1.setTauxCouverture( detailFactureIndivPrestaDTO.getTauxCouverture() );
        detailFactureIndivPrestaDTO1.setPrestationId( detailFactureIndivPrestaDTO.getPrestationId() );
        detailFactureIndivPrestaDTO1.setPrestation( detailFactureIndivPrestaDTO.getPrestation() );
        detailFactureIndivPrestaDTO1.setProvenance( detailFactureIndivPrestaDTO.getProvenance() );

        return detailFactureIndivPrestaDTO1;
    }

    @Override
    public DetailFactureIndivPresta toEntity(DetailFactureIndivPrestaDTO detailFactureIndivPrestaDTO) {
        if ( detailFactureIndivPrestaDTO == null ) {
            return null;
        }

        DetailFactureIndivPresta detailFactureIndivPresta = new DetailFactureIndivPresta();

        detailFactureIndivPresta.setFactureIndividuel( factureIndividuelMapper.toEntity( detailFactureIndivPrestaDTO.getFactureIndividuel() ) );
        detailFactureIndivPresta.setId( detailFactureIndivPrestaDTO.getId() );
        detailFactureIndivPresta.setMontant( detailFactureIndivPrestaDTO.getMontant() );
        detailFactureIndivPresta.setQuantite( detailFactureIndivPrestaDTO.getQuantite() );
        detailFactureIndivPresta.setMesure( detailFactureIndivPrestaDTO.getMesure() );
        detailFactureIndivPresta.setTauxCouverture( detailFactureIndivPrestaDTO.getTauxCouverture() );
        detailFactureIndivPresta.setPrestationId( detailFactureIndivPrestaDTO.getPrestationId() );

        return detailFactureIndivPresta;
    }
}
