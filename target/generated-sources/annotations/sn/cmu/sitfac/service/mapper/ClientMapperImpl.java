package sn.cmu.sitfac.service.mapper;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import sn.cmu.sitfac.domain.Client;
import sn.cmu.sitfac.domain.TypeClient;
import sn.cmu.sitfac.service.dto.ClientDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-08-22T13:55:58+0000",
    comments = "version: 1.2.0.Final, compiler: javac, environment: Java 1.8.0_451 (Oracle Corporation)"
)
@Component
public class ClientMapperImpl implements ClientMapper {

    @Autowired
    private TypeClientMapper typeClientMapper;

    @Override
    public List<Client> toEntity(List<ClientDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<Client> list = new ArrayList<Client>( dtoList.size() );
        for ( ClientDTO clientDTO : dtoList ) {
            list.add( toEntity( clientDTO ) );
        }

        return list;
    }

    @Override
    public List<ClientDTO> toDto(List<Client> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<ClientDTO> list = new ArrayList<ClientDTO>( entityList.size() );
        for ( Client client : entityList ) {
            list.add( toDto( client ) );
        }

        return list;
    }

    @Override
    public ClientDTO toDto(Client client) {
        if ( client == null ) {
            return null;
        }

        ClientDTO clientDTO = new ClientDTO();

        Long id = clientTypeClientId( client );
        if ( id != null ) {
            clientDTO.setTypeClientId( id );
        }
        clientDTO.setRegionId( client.getRegionId() );
        clientDTO.setId( client.getId() );
        clientDTO.setNom( client.getNom() );
        clientDTO.setPrenom( client.getPrenom() );
        clientDTO.setTelephone( client.getTelephone() );
        clientDTO.setEmail( client.getEmail() );
        clientDTO.setAdresse( client.getAdresse() );
        clientDTO.setProfession( client.getProfession() );
        clientDTO.setPersonnePhysiqueId( client.getPersonnePhysiqueId() );
        clientDTO.setPrestataireId( client.getPrestataireId() );
        clientDTO.setTypeBeneficiaireId( client.getTypeBeneficiaireId() );
        clientDTO.setUserIdInsert( client.getUserIdInsert() );
        clientDTO.setDateInsert( client.getDateInsert() );
        clientDTO.setUserIdUpdate( client.getUserIdUpdate() );
        clientDTO.setLastDateUpdate( client.getLastDateUpdate() );
        clientDTO.setNumero( client.getNumero() );
        clientDTO.setGenre( client.getGenre() );
        clientDTO.setDateNaissance( client.getDateNaissance() );
        clientDTO.setNomMere( client.getNomMere() );
        clientDTO.setPrenomMere( client.getPrenomMere() );
        clientDTO.setPrenomPere( client.getPrenomPere() );
        clientDTO.setCniPere( client.getCniPere() );
        clientDTO.setCniMere( client.getCniMere() );
        clientDTO.setPiece( client.getPiece() );
        clientDTO.setTypePiece( client.getTypePiece() );

        return clientDTO;
    }

    @Override
    public Client toEntity(ClientDTO clientDTO) {
        if ( clientDTO == null ) {
            return null;
        }

        Client client = new Client();

        client.setTypeClient( typeClientMapper.fromId( clientDTO.getTypeClientId() ) );
        client.setRegionId( clientDTO.getRegionId() );
        client.setId( clientDTO.getId() );
        client.setNom( clientDTO.getNom() );
        client.setPrenom( clientDTO.getPrenom() );
        client.setTelephone( clientDTO.getTelephone() );
        client.setEmail( clientDTO.getEmail() );
        client.setAdresse( clientDTO.getAdresse() );
        client.setProfession( clientDTO.getProfession() );
        client.setPersonnePhysiqueId( clientDTO.getPersonnePhysiqueId() );
        client.setPrestataireId( clientDTO.getPrestataireId() );
        client.setTypeBeneficiaireId( clientDTO.getTypeBeneficiaireId() );
        client.setUserIdInsert( clientDTO.getUserIdInsert() );
        client.setDateInsert( clientDTO.getDateInsert() );
        client.setUserIdUpdate( clientDTO.getUserIdUpdate() );
        client.setLastDateUpdate( clientDTO.getLastDateUpdate() );
        client.setNumero( clientDTO.getNumero() );
        client.setGenre( clientDTO.getGenre() );
        client.setDateNaissance( clientDTO.getDateNaissance() );
        client.setNomMere( clientDTO.getNomMere() );
        client.setPrenomMere( clientDTO.getPrenomMere() );
        client.setPrenomPere( clientDTO.getPrenomPere() );
        client.setCniPere( clientDTO.getCniPere() );
        client.setCniMere( clientDTO.getCniMere() );
        client.setPiece( clientDTO.getPiece() );
        client.setTypePiece( clientDTO.getTypePiece() );

        return client;
    }

    private Long clientTypeClientId(Client client) {
        if ( client == null ) {
            return null;
        }
        TypeClient typeClient = client.getTypeClient();
        if ( typeClient == null ) {
            return null;
        }
        Long id = typeClient.getId();
        if ( id == null ) {
            return null;
        }
        return id;
    }
}
