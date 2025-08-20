package sn.cmu.sitfac.service.dto;

import java.util.List;

/**
 * A DTO for the FactureIndivAvecDetail entity.
 */
public class FactureIndivAvecDetailDtos  {

    private FactureIndividuelDTO fi;

    private List<DetailFactureIndivPrestaDTO> dfi;

    private ClientDTO client;

    private StructureDTO assureur;

    private TypeBeneficiaireDTOS typeBeneficiaire;

    private UserInfosDTO userInfos;

    private InfosFactureIndividuelleDto infosFacture;

    private List<PrestationChoisieDto> prestationsChoisies;

    public FactureIndividuelDTO getFi() {
        return fi;
    }

    public void setFi(FactureIndividuelDTO fi) {
        this.fi = fi;
    }

    public List<DetailFactureIndivPrestaDTO> getDfi() {
        return dfi;
    }

    public void setDfi(List<DetailFactureIndivPrestaDTO> dfi) {
        this.dfi = dfi;
    }

    public UserInfosDTO getUserInfos() {
        return userInfos;
    }

    public void setUserInfos(UserInfosDTO userInfos) {
        this.userInfos = userInfos;
    }

    public InfosFactureIndividuelleDto getInfosFacture() {
        return infosFacture;
    }

    public void setInfosFacture(InfosFactureIndividuelleDto infosFacture) {
        this.infosFacture = infosFacture;
    }

    public List<PrestationChoisieDto> getPrestationsChoisies() {
        return prestationsChoisies;
    }

    public void setPrestationsChoisies(List<PrestationChoisieDto> prestationsChoisies) {
        this.prestationsChoisies = prestationsChoisies;
    }

    public ClientDTO getClient() {
        return client;
    }

    public void setClient(ClientDTO client) {
        this.client = client;
    }

    public StructureDTO getAssureur() {
        return assureur;
    }

    public void setAssureur(StructureDTO assureur) {
        this.assureur = assureur;
    }

    public TypeBeneficiaireDTOS getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTOS typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    @Override
    public String toString() {
        return "FactureIndivAvecDetailDto [assureur=" + assureur + ", client=" + client + ", dfi=" + dfi + ", fi=" + fi
                + ", infosFacture=" + infosFacture + ", prestationsChoisies=" + prestationsChoisies
                + ", typeBeneficiaire=" + typeBeneficiaire + ", userInfos=" + userInfos + "]";
    }




}
