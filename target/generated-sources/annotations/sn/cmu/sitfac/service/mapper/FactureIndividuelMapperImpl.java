package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.domain.PrestataireSoins;
import sn.cmu.sitfac.domain.Services;
import sn.cmu.sitfac.service.dto.FactureIndividuelDTO;
import sn.cmu.sitfac.service.dto.PrestataireSoinsDTO;
import sn.cmu.sitfac.service.dto.ServicesDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class FactureIndividuelMapperImpl implements FactureIndividuelMapper {

    @Override
    public List<FactureIndividuel> toEntity(List<FactureIndividuelDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<FactureIndividuel> list = new ArrayList<FactureIndividuel>( dtoList.size() );
        for ( FactureIndividuelDTO factureIndividuelDTO : dtoList ) {
            list.add( toEntity( factureIndividuelDTO ) );
        }

        return list;
    }

    @Override
    public List<FactureIndividuelDTO> toDto(List<FactureIndividuel> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<FactureIndividuelDTO> list = new ArrayList<FactureIndividuelDTO>( entityList.size() );
        for ( FactureIndividuel factureIndividuel : entityList ) {
            list.add( toDto( factureIndividuel ) );
        }

        return list;
    }

    @Override
    public FactureIndividuelDTO toDto(FactureIndividuel factureIndividuel) {
        if ( factureIndividuel == null ) {
            return null;
        }

        FactureIndividuelDTO factureIndividuelDTO = new FactureIndividuelDTO();

        factureIndividuelDTO.setServices( servicesToServicesDTO( factureIndividuel.getServices() ) );
        factureIndividuelDTO.setPrestataireSoins( prestataireSoinsToPrestataireSoinsDTO( factureIndividuel.getPrestataireSoins() ) );
        factureIndividuelDTO.setIdTypeStructure( factureIndividuel.getIdTypeStructure() );
        factureIndividuelDTO.setIdRegion( factureIndividuel.getIdRegion() );
        factureIndividuelDTO.setEstGratuit( factureIndividuel.getEstGratuit() );
        factureIndividuelDTO.setNumeroOrdrePatient( factureIndividuel.getNumeroOrdrePatient() );
        factureIndividuelDTO.setId( factureIndividuel.getId() );
        factureIndividuelDTO.setNumero( factureIndividuel.getNumero() );
        factureIndividuelDTO.setInsertUserId( factureIndividuel.getInsertUserId() );
        factureIndividuelDTO.setUpdateUserId( factureIndividuel.getUpdateUserId() );
        factureIndividuelDTO.setVersion( factureIndividuel.getVersion() );
        factureIndividuelDTO.setModeIdentification( factureIndividuel.getModeIdentification() );
        factureIndividuelDTO.setTypePiece( factureIndividuel.getTypePiece() );
        factureIndividuelDTO.setCatTypeBeneficiaireId( factureIndividuel.getCatTypeBeneficiaireId() );
        factureIndividuelDTO.setNimeroPiece( factureIndividuel.getNimeroPiece() );
        factureIndividuelDTO.setMontant( factureIndividuel.getMontant() );
        factureIndividuelDTO.setPersonnePhysiqueId( factureIndividuel.getPersonnePhysiqueId() );
        factureIndividuelDTO.setPointPrestationId( factureIndividuel.getPointPrestationId() );
        factureIndividuelDTO.setAssureurId( factureIndividuel.getAssureurId() );
        factureIndividuelDTO.setServiceId( factureIndividuel.getServiceId() );
        factureIndividuelDTO.setAccompagnantNom( factureIndividuel.getAccompagnantNom() );
        factureIndividuelDTO.setAccompagnantPrenom( factureIndividuel.getAccompagnantPrenom() );
        factureIndividuelDTO.setAccompagnantCni( factureIndividuel.getAccompagnantCni() );
        factureIndividuelDTO.setAccompagnantRelation( factureIndividuel.getAccompagnantRelation() );
        factureIndividuelDTO.setAccompagnantTel( factureIndividuel.getAccompagnantTel() );
        factureIndividuelDTO.setServiceTraitant( factureIndividuel.getServiceTraitant() );
        factureIndividuelDTO.setMedecinTraitant( factureIndividuel.getMedecinTraitant() );
        factureIndividuelDTO.setTicketModerateur( factureIndividuel.getTicketModerateur() );
        factureIndividuelDTO.setTiersPayant( factureIndividuel.getTiersPayant() );
        factureIndividuelDTO.setNatureFacture( factureIndividuel.getNatureFacture() );
        factureIndividuelDTO.setDataObject( factureIndividuel.getDataObject() );
        factureIndividuelDTO.setEtat( factureIndividuel.getEtat() );
        factureIndividuelDTO.setIsAccepted( factureIndividuel.isIsAccepted() );
        factureIndividuelDTO.setTypeBeneficiaireId( factureIndividuel.getTypeBeneficiaireId() );
        factureIndividuelDTO.setPrestataireId( factureIndividuel.getPrestataireId() );
        factureIndividuelDTO.setInsertDate( factureIndividuel.getInsertDate() );
        factureIndividuelDTO.setUpdateDate( factureIndividuel.getUpdateDate() );
        factureIndividuelDTO.setDateEmission( factureIndividuel.getDateEmission() );
        factureIndividuelDTO.setDateReception( factureIndividuel.getDateReception() );
        factureIndividuelDTO.setDatePrestation( factureIndividuel.getDatePrestation() );
        factureIndividuelDTO.setProvenance( factureIndividuel.getProvenance() );
        factureIndividuelDTO.setIsCorrected( factureIndividuel.isIsCorrected() );

        return factureIndividuelDTO;
    }

    @Override
    public FactureIndividuel toEntity(FactureIndividuelDTO factureIndividuelDTO) {
        if ( factureIndividuelDTO == null ) {
            return null;
        }

        FactureIndividuel factureIndividuel = new FactureIndividuel();

        factureIndividuel.setServices( servicesDTOToServices( factureIndividuelDTO.getServices() ) );
        factureIndividuel.setPrestataireSoins( prestataireSoinsDTOToPrestataireSoins( factureIndividuelDTO.getPrestataireSoins() ) );
        factureIndividuel.setIdTypeStructure( factureIndividuelDTO.getIdTypeStructure() );
        factureIndividuel.setIdRegion( factureIndividuelDTO.getIdRegion() );
        factureIndividuel.setEstGratuit( factureIndividuelDTO.getEstGratuit() );
        factureIndividuel.setNumeroOrdrePatient( factureIndividuelDTO.getNumeroOrdrePatient() );
        factureIndividuel.setId( factureIndividuelDTO.getId() );
        factureIndividuel.setNumero( factureIndividuelDTO.getNumero() );
        factureIndividuel.setInsertUserId( factureIndividuelDTO.getInsertUserId() );
        factureIndividuel.setUpdateUserId( factureIndividuelDTO.getUpdateUserId() );
        factureIndividuel.setVersion( factureIndividuelDTO.getVersion() );
        factureIndividuel.setModeIdentification( factureIndividuelDTO.getModeIdentification() );
        factureIndividuel.setTypePiece( factureIndividuelDTO.getTypePiece() );
        factureIndividuel.setNimeroPiece( factureIndividuelDTO.getNimeroPiece() );
        factureIndividuel.setMontant( factureIndividuelDTO.getMontant() );
        factureIndividuel.setPersonnePhysiqueId( factureIndividuelDTO.getPersonnePhysiqueId() );
        factureIndividuel.setPrestataireId( factureIndividuelDTO.getPrestataireId() );
        factureIndividuel.setPointPrestationId( factureIndividuelDTO.getPointPrestationId() );
        factureIndividuel.setAssureurId( factureIndividuelDTO.getAssureurId() );
        factureIndividuel.setServiceId( factureIndividuelDTO.getServiceId() );
        factureIndividuel.setAccompagnantNom( factureIndividuelDTO.getAccompagnantNom() );
        factureIndividuel.setAccompagnantPrenom( factureIndividuelDTO.getAccompagnantPrenom() );
        factureIndividuel.setAccompagnantCni( factureIndividuelDTO.getAccompagnantCni() );
        factureIndividuel.setAccompagnantRelation( factureIndividuelDTO.getAccompagnantRelation() );
        factureIndividuel.setAccompagnantTel( factureIndividuelDTO.getAccompagnantTel() );
        factureIndividuel.setServiceTraitant( factureIndividuelDTO.getServiceTraitant() );
        factureIndividuel.setMedecinTraitant( factureIndividuelDTO.getMedecinTraitant() );
        factureIndividuel.setTicketModerateur( factureIndividuelDTO.getTicketModerateur() );
        factureIndividuel.setTiersPayant( factureIndividuelDTO.getTiersPayant() );
        factureIndividuel.setNatureFacture( factureIndividuelDTO.getNatureFacture() );
        factureIndividuel.setDataObject( factureIndividuelDTO.getDataObject() );
        factureIndividuel.setEtat( factureIndividuelDTO.getEtat() );
        factureIndividuel.setIsAccepted( factureIndividuelDTO.getIsAccepted() );
        factureIndividuel.setCatTypeBeneficiaireId( factureIndividuelDTO.getCatTypeBeneficiaireId() );
        factureIndividuel.setTypeBeneficiaireId( factureIndividuelDTO.getTypeBeneficiaireId() );
        factureIndividuel.setInsertDate( factureIndividuelDTO.getInsertDate() );
        factureIndividuel.setUpdateDate( factureIndividuelDTO.getUpdateDate() );
        factureIndividuel.setDateEmission( factureIndividuelDTO.getDateEmission() );
        factureIndividuel.setDateReception( factureIndividuelDTO.getDateReception() );
        factureIndividuel.setDatePrestation( factureIndividuelDTO.getDatePrestation() );
        factureIndividuel.setProvenance( factureIndividuelDTO.getProvenance() );
        factureIndividuel.setIsCorrected( factureIndividuelDTO.isIsCorrected() );

        return factureIndividuel;
    }

    protected ServicesDTO servicesToServicesDTO(Services services) {
        if ( services == null ) {
            return null;
        }

        ServicesDTO servicesDTO = new ServicesDTO();

        servicesDTO.setId( services.getId() );
        servicesDTO.setCode( services.getCode() );
        servicesDTO.setLibelle( services.getLibelle() );
        servicesDTO.setEtat( services.getEtat() );
        servicesDTO.setDate_creation( services.getDate_creation() );
        servicesDTO.setId_user_insert( services.getId_user_insert() );
        servicesDTO.setDate_last_update( services.getDate_last_update() );
        servicesDTO.setId_last_user_update( services.getId_last_user_update() );
        servicesDTO.setStructure_id( services.getStructure_id() );

        return servicesDTO;
    }

    protected PrestataireSoinsDTO prestataireSoinsToPrestataireSoinsDTO(PrestataireSoins prestataireSoins) {
        if ( prestataireSoins == null ) {
            return null;
        }

        PrestataireSoinsDTO prestataireSoinsDTO = new PrestataireSoinsDTO();

        prestataireSoinsDTO.setId( prestataireSoins.getId() );
        prestataireSoinsDTO.setNom( prestataireSoins.getNom() );
        prestataireSoinsDTO.setPrenom( prestataireSoins.getPrenom() );
        prestataireSoinsDTO.setSexe( prestataireSoins.getSexe() );
        prestataireSoinsDTO.setAdresse( prestataireSoins.getAdresse() );
        prestataireSoinsDTO.setTelephone( prestataireSoins.getTelephone() );
        prestataireSoinsDTO.setDateNaissance( prestataireSoins.getDateNaissance() );
        prestataireSoinsDTO.setEmail( prestataireSoins.getEmail() );
        prestataireSoinsDTO.setTypePiece( prestataireSoins.getTypePiece() );
        prestataireSoinsDTO.setPiece( prestataireSoins.getPiece() );
        prestataireSoinsDTO.setEtat( prestataireSoins.getEtat() );
        prestataireSoinsDTO.setDateCreation( prestataireSoins.getDateCreation() );
        prestataireSoinsDTO.setIdUserInsert( prestataireSoins.getIdUserInsert() );
        prestataireSoinsDTO.setDateLastUpdate( prestataireSoins.getDateLastUpdate() );
        prestataireSoinsDTO.setIdLastUserUpdate( prestataireSoins.getIdLastUserUpdate() );
        prestataireSoinsDTO.setSpecialiteId( prestataireSoins.getSpecialiteId() );
        prestataireSoinsDTO.setSpecialite( prestataireSoins.getSpecialite() );
        prestataireSoinsDTO.setStructureId( prestataireSoins.getStructureId() );

        return prestataireSoinsDTO;
    }

    protected Services servicesDTOToServices(ServicesDTO servicesDTO) {
        if ( servicesDTO == null ) {
            return null;
        }

        Services services = new Services();

        services.setId( servicesDTO.getId() );
        services.setCode( servicesDTO.getCode() );
        services.setLibelle( servicesDTO.getLibelle() );
        services.setEtat( servicesDTO.getEtat() );
        services.setDate_creation( servicesDTO.getDate_creation() );
        services.setId_user_insert( servicesDTO.getId_user_insert() );
        services.setDate_last_update( servicesDTO.getDate_last_update() );
        services.setId_last_user_update( servicesDTO.getId_last_user_update() );
        services.setStructure_id( servicesDTO.getStructure_id() );

        return services;
    }

    protected PrestataireSoins prestataireSoinsDTOToPrestataireSoins(PrestataireSoinsDTO prestataireSoinsDTO) {
        if ( prestataireSoinsDTO == null ) {
            return null;
        }

        PrestataireSoins prestataireSoins = new PrestataireSoins();

        prestataireSoins.setId( prestataireSoinsDTO.getId() );
        prestataireSoins.setNom( prestataireSoinsDTO.getNom() );
        prestataireSoins.setPrenom( prestataireSoinsDTO.getPrenom() );
        prestataireSoins.setSexe( prestataireSoinsDTO.getSexe() );
        prestataireSoins.setAdresse( prestataireSoinsDTO.getAdresse() );
        prestataireSoins.setTelephone( prestataireSoinsDTO.getTelephone() );
        prestataireSoins.setDateNaissance( prestataireSoinsDTO.getDateNaissance() );
        prestataireSoins.setEmail( prestataireSoinsDTO.getEmail() );
        prestataireSoins.setTypePiece( prestataireSoinsDTO.getTypePiece() );
        prestataireSoins.setPiece( prestataireSoinsDTO.getPiece() );
        prestataireSoins.setEtat( prestataireSoinsDTO.getEtat() );
        prestataireSoins.setDateCreation( prestataireSoinsDTO.getDateCreation() );
        prestataireSoins.setIdUserInsert( prestataireSoinsDTO.getIdUserInsert() );
        prestataireSoins.setDateLastUpdate( prestataireSoinsDTO.getDateLastUpdate() );
        prestataireSoins.setIdLastUserUpdate( prestataireSoinsDTO.getIdLastUserUpdate() );
        prestataireSoins.setSpecialiteId( prestataireSoinsDTO.getSpecialiteId() );
        prestataireSoins.setSpecialite( prestataireSoinsDTO.getSpecialite() );
        prestataireSoins.setStructureId( prestataireSoinsDTO.getStructureId() );

        return prestataireSoins;
    }
}
