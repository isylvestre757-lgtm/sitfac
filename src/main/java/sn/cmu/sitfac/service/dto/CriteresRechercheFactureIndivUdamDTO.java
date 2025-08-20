package sn.cmu.sitfac.service.dto;
import java.io.Serializable;

/**
 * A DTO for the CriteresRechercheFactureIndiv.
 */
public class CriteresRechercheFactureIndivUdamDTO implements Serializable {

    String typePiece;
    String piece;
    String codeAssure;
    String telephone;
    String sexe;

    

    public String getTypePiece() {
        return typePiece;
    }

    public void setTypePiece(String typePiece) {
        this.typePiece = typePiece;
    }

    public String getPiece() {
        return piece;
    }

    public void setPiece(String piece) {
        this.piece = piece;
    }

    public String getCodeAssure() {
        return codeAssure;
    }

    public void setCodeAssure(String codeAssure) {
        this.codeAssure = codeAssure;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getSexe() {
        return sexe;
    }

    public void setSexe(String sexe) {
        this.sexe = sexe;
    }


    public CriteresRechercheFactureIndivUdamDTO(String typePiece, String piece, String sexe, String codeAssure,
            String telephone) {
        this.typePiece = typePiece;
        this.piece = piece;
        this.sexe = sexe;
        this.codeAssure = codeAssure;
        this.telephone = telephone;
    }
  
    
}
