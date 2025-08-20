package sn.cmu.sitfac.repository;

import sn.cmu.sitfac.domain.Client;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;


/**
 * Spring Data  repository for the Client entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    @Query("SELECT client FROM Client client where ?1 in client.typePiece  and client.piece = ?2 GROUP BY client.piece ")
    public Optional<Client> getClientByPieceTypePiece(String typePiece, String piece);

    @Query("SELECT client FROM Client client where  client.nom = ?1  and client.prenom like %?2%  and client.dateNaissance = ?3")
    public List<Client> getClientByCriteres(String nom, String prenom, LocalDate dateNaissance);
    
    @Query("SELECT client FROM Client client where  client.personnePhysiqueId IN ?1")
    public List<Client> getClientByPersonnePhysiques(List<Long> personnePhysiqueIds);

    @Query("SELECT client FROM Client client where  client.personnePhysiqueId = ?1")
    public Optional<Client> getClientByPersonnePhysique(Long personnePhysiqueId);

    @Query("SELECT client FROM Client client where client.prestataireId = ?1 and ?2 in client.typePiece  and client.piece = ?3 and client.dateNaissance = ?4  GROUP BY client.piece ")
    public List<Client> getClientByPrestataire(Long prestataireId, String typePiece, String piece, LocalDate dateNaissance);

    

    
}
