package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.EnrolUser;
import sn.cmu.sitfac.service.dto.EnrolUserDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class EnrolUserMapperImpl implements EnrolUserMapper {

    @Override
    public EnrolUser toEntity(EnrolUserDTO dto) {
        if ( dto == null ) {
            return null;
        }

        EnrolUser enrolUser = new EnrolUser();

        enrolUser.setId( dto.getId() );
        enrolUser.setNumeroEnrolement( dto.getNumeroEnrolement() );
        enrolUser.setDateEnrolement( dto.getDateEnrolement() );
        enrolUser.setUserEnrolementId( dto.getUserEnrolementId() );
        enrolUser.setStructureId( dto.getStructureId() );
        enrolUser.setNumeroLecteurCarte( dto.getNumeroLecteurCarte() );
        enrolUser.setNumeroLecteurEmpreinte( dto.getNumeroLecteurEmpreinte() );
        enrolUser.setModeLecture( dto.getModeLecture() );
        enrolUser.setModeIdentification( dto.getModeIdentification() );
        enrolUser.setTypePiece( dto.getTypePiece() );
        enrolUser.setNumeroPiece( dto.getNumeroPiece() );
        enrolUser.setDataObject( dto.getDataObject() );
        enrolUser.setEtat( dto.getEtat() );
        enrolUser.setLogin( dto.getLogin() );
        enrolUser.setPrenom( dto.getPrenom() );
        enrolUser.setNom( dto.getNom() );
        enrolUser.setAdresse( dto.getAdresse() );
        enrolUser.setDateExpiration( dto.getDateExpiration() );
        enrolUser.setDateDelivrance( dto.getDateDelivrance() );
        enrolUser.setDateNaissance( dto.getDateNaissance() );
        enrolUser.setGenre( dto.getGenre() );

        return enrolUser;
    }

    @Override
    public EnrolUserDTO toDto(EnrolUser entity) {
        if ( entity == null ) {
            return null;
        }

        EnrolUserDTO enrolUserDTO = new EnrolUserDTO();

        enrolUserDTO.setId( entity.getId() );
        enrolUserDTO.setNumeroEnrolement( entity.getNumeroEnrolement() );
        enrolUserDTO.setDateEnrolement( entity.getDateEnrolement() );
        enrolUserDTO.setUserEnrolementId( entity.getUserEnrolementId() );
        enrolUserDTO.setStructureId( entity.getStructureId() );
        enrolUserDTO.setNumeroLecteurCarte( entity.getNumeroLecteurCarte() );
        enrolUserDTO.setNumeroLecteurEmpreinte( entity.getNumeroLecteurEmpreinte() );
        enrolUserDTO.setModeLecture( entity.getModeLecture() );
        enrolUserDTO.setModeIdentification( entity.getModeIdentification() );
        enrolUserDTO.setTypePiece( entity.getTypePiece() );
        enrolUserDTO.setNumeroPiece( entity.getNumeroPiece() );
        enrolUserDTO.setDataObject( entity.getDataObject() );
        enrolUserDTO.setEtat( entity.getEtat() );
        enrolUserDTO.setLogin( entity.getLogin() );
        enrolUserDTO.setPrenom( entity.getPrenom() );
        enrolUserDTO.setNom( entity.getNom() );
        enrolUserDTO.setAdresse( entity.getAdresse() );
        enrolUserDTO.setDateExpiration( entity.getDateExpiration() );
        enrolUserDTO.setDateDelivrance( entity.getDateDelivrance() );
        enrolUserDTO.setDateNaissance( entity.getDateNaissance() );
        enrolUserDTO.setGenre( entity.getGenre() );

        return enrolUserDTO;
    }

    @Override
    public List<EnrolUser> toEntity(List<EnrolUserDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<EnrolUser> list = new ArrayList<EnrolUser>( dtoList.size() );
        for ( EnrolUserDTO enrolUserDTO : dtoList ) {
            list.add( toEntity( enrolUserDTO ) );
        }

        return list;
    }

    @Override
    public List<EnrolUserDTO> toDto(List<EnrolUser> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<EnrolUserDTO> list = new ArrayList<EnrolUserDTO>( entityList.size() );
        for ( EnrolUser enrolUser : entityList ) {
            list.add( toDto( enrolUser ) );
        }

        return list;
    }
}
