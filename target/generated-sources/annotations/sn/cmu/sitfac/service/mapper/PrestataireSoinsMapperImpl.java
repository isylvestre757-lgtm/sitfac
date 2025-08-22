package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.PrestataireSoins;
import sn.cmu.sitfac.service.dto.PrestataireSoinsDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:57+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class PrestataireSoinsMapperImpl implements PrestataireSoinsMapper {

    @Override
    public PrestataireSoins toEntity(PrestataireSoinsDTO dto) {
        if ( dto == null ) {
            return null;
        }

        PrestataireSoins prestataireSoins = new PrestataireSoins();

        prestataireSoins.setId( dto.getId() );
        prestataireSoins.setNom( dto.getNom() );
        prestataireSoins.setPrenom( dto.getPrenom() );
        prestataireSoins.setSexe( dto.getSexe() );
        prestataireSoins.setAdresse( dto.getAdresse() );
        prestataireSoins.setTelephone( dto.getTelephone() );
        prestataireSoins.setDateNaissance( dto.getDateNaissance() );
        prestataireSoins.setEmail( dto.getEmail() );
        prestataireSoins.setTypePiece( dto.getTypePiece() );
        prestataireSoins.setPiece( dto.getPiece() );
        prestataireSoins.setEtat( dto.getEtat() );
        prestataireSoins.setDateCreation( dto.getDateCreation() );
        prestataireSoins.setIdUserInsert( dto.getIdUserInsert() );
        prestataireSoins.setDateLastUpdate( dto.getDateLastUpdate() );
        prestataireSoins.setIdLastUserUpdate( dto.getIdLastUserUpdate() );
        prestataireSoins.setSpecialiteId( dto.getSpecialiteId() );
        prestataireSoins.setSpecialite( dto.getSpecialite() );
        prestataireSoins.setStructureId( dto.getStructureId() );

        return prestataireSoins;
    }

    @Override
    public PrestataireSoinsDTO toDto(PrestataireSoins entity) {
        if ( entity == null ) {
            return null;
        }

        PrestataireSoinsDTO prestataireSoinsDTO = new PrestataireSoinsDTO();

        prestataireSoinsDTO.setId( entity.getId() );
        prestataireSoinsDTO.setNom( entity.getNom() );
        prestataireSoinsDTO.setPrenom( entity.getPrenom() );
        prestataireSoinsDTO.setSexe( entity.getSexe() );
        prestataireSoinsDTO.setAdresse( entity.getAdresse() );
        prestataireSoinsDTO.setTelephone( entity.getTelephone() );
        prestataireSoinsDTO.setDateNaissance( entity.getDateNaissance() );
        prestataireSoinsDTO.setEmail( entity.getEmail() );
        prestataireSoinsDTO.setTypePiece( entity.getTypePiece() );
        prestataireSoinsDTO.setPiece( entity.getPiece() );
        prestataireSoinsDTO.setEtat( entity.getEtat() );
        prestataireSoinsDTO.setDateCreation( entity.getDateCreation() );
        prestataireSoinsDTO.setIdUserInsert( entity.getIdUserInsert() );
        prestataireSoinsDTO.setDateLastUpdate( entity.getDateLastUpdate() );
        prestataireSoinsDTO.setIdLastUserUpdate( entity.getIdLastUserUpdate() );
        prestataireSoinsDTO.setSpecialiteId( entity.getSpecialiteId() );
        prestataireSoinsDTO.setSpecialite( entity.getSpecialite() );
        prestataireSoinsDTO.setStructureId( entity.getStructureId() );

        return prestataireSoinsDTO;
    }

    @Override
    public List<PrestataireSoins> toEntity(List<PrestataireSoinsDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<PrestataireSoins> list = new ArrayList<PrestataireSoins>( dtoList.size() );
        for ( PrestataireSoinsDTO prestataireSoinsDTO : dtoList ) {
            list.add( toEntity( prestataireSoinsDTO ) );
        }

        return list;
    }

    @Override
    public List<PrestataireSoinsDTO> toDto(List<PrestataireSoins> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<PrestataireSoinsDTO> list = new ArrayList<PrestataireSoinsDTO>( entityList.size() );
        for ( PrestataireSoins prestataireSoins : entityList ) {
            list.add( toDto( prestataireSoins ) );
        }

        return list;
    }
}
