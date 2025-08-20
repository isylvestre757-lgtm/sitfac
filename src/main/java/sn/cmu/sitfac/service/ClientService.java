package sn.cmu.sitfac.service;

import sn.cmu.sitfac.domain.Client;
import sn.cmu.sitfac.repository.ClientRepository;
import sn.cmu.sitfac.service.dto.ClientDTO;
import sn.cmu.sitfac.service.mapper.ClientMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service Implementation for managing Client.
 */
@Service
@Transactional
public class ClientService {

    private final Logger log = LoggerFactory.getLogger(ClientService.class);

    private final ClientRepository clientRepository;

    private final ClientMapper clientMapper;

    public ClientService(ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    /**
     * Save a client.
     *
     * @param clientDTO the entity to save
     * @return the persisted entity
     */
    public ClientDTO save(ClientDTO clientDTO) {
        log.debug("Request to save Client : {}", clientDTO);
        Client client = clientMapper.toEntity(clientDTO);
        client = clientRepository.save(client);
        return clientMapper.toDto(client);
    }

    /**
     * Get all the clients.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<ClientDTO> findAll(Pageable pageable) {
        log.debug("Request to get all Clients");
        return clientRepository.findAll(pageable)
            .map(clientMapper::toDto);
    }


    /**
     * Get one client by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<ClientDTO> findOne(Long id) {
        log.debug("Request to get Client : {}", id);
        return clientRepository.findById(id)
            .map(clientMapper::toDto);
    }

    /**
     * Delete the client by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete Client : {}", id);        clientRepository.deleteById(id);
    }

    
    /**
     * Get one client by typePiece, piece
     *
     * @param typePiece, piece
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<ClientDTO> getClientByPieceTypePiece(String typePiece, String piece) {
        log.debug("Request to get Client By TypePiece and Piece : {} - {}", typePiece, piece);
        return clientRepository.getClientByPieceTypePiece(typePiece, piece)
            .map(clientMapper::toDto);
    }

    /**
     * Get one client by personnePhysiqueId
     *
     * @param personnePhysiqueId
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<ClientDTO> getClientByPersonnePhysique(Long personnePhysiqueId) {
        log.debug("Request to get Client By personnePhysiqueId : {}", personnePhysiqueId);
        return clientRepository.getClientByPersonnePhysique(personnePhysiqueId)
            .map(clientMapper::toDto);
    }

    

    /**
     * Get one client by nom, prenom, dateNaissance, nomMere, prenomMere, prenomPere, cniMere, cniPere
     *
     * @param nom, prenom, dateNaissance, 
     * @return the entity
     */
    @Transactional(readOnly = true)
    public List<ClientDTO> getClientByCriteres(String nom, String prenom, LocalDate dateNaissance) {
        log.debug("Request to get Client By nom, prenom, dateNaissance : {} - {}", nom, prenom);
        return clientRepository.getClientByCriteres(nom, prenom, dateNaissance).stream()
        .map(clientMapper::toDto)
        .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one client by nom, prenom, dateNaissance, nomMere, prenomMere, prenomPere, cniMere, cniPere
     *
     * @param nom, prenom, dateNaissance, nomMere, prenomMere, prenomPere, cniMere, cniPere
     * @return the entity
     */
    @Transactional(readOnly = true)
    public List<ClientDTO> getClientByPersonnePhysiques(List<Long> personnePhysiqueIds) {
        log.debug("Request to get Client By personnePhysiqueIds {}", personnePhysiqueIds);
        return clientRepository.getClientByPersonnePhysiques(personnePhysiqueIds).stream()
        .map(clientMapper::toDto)
        .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get one client by typePiece, piece
     *
     * @param typePiece, piece
     * @return the entity
     */
    @Transactional(readOnly = true)
    public List<ClientDTO> getClientByPrestataire(Long prestataireId, String typePiece, String piece, LocalDate dateNaissance) {
        log.debug("Request to get Client By Prestataire : {} - {} - {} - {}", prestataireId, typePiece, piece, dateNaissance);
        return clientRepository.getClientByPrestataire(prestataireId, typePiece, piece, dateNaissance).stream()
            .map(clientMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

}
