package sn.cmu.sitfac.service.dto;

import java.util.List;

import sn.cmu.sitfac.domain.enumeration.TypeFacturation;

/**
 * A DTO for the FactureIndivAvecDetail entity.
 */
public class FactureIndivUdamAvecDetailDTO  {

    private FactureIndividuelDTO fi;

    private List<DetailFactureIndivForfaitDTO> dfif;

    private List<DetailFactureIndivPrestaDTO> dfip;

    private ClientDTO client;

    private StructureDTO assureur;

    private TypeBeneficiaireDTO typeBeneficiaire;

    private UserInfosDTO userInfos;

    private InfosFactureIndividuelleDto infosFacture;

    private List<ForfaitChoisiDTO> forfaitsChoisis;

    private List<PrestationChoisieDto> prestationsChoisies;

    private TypeFacturation typeFacturation;

    public FactureIndividuelDTO getFi() {
        return fi;
    }

    public void setFi(FactureIndividuelDTO fi) {
        this.fi = fi;
    }

    public List<DetailFactureIndivForfaitDTO> getDfif() {
        return dfif;
    }

    public void setDfif(List<DetailFactureIndivForfaitDTO> dfif) {
        this.dfif = dfif;
    }


    public List<DetailFactureIndivPrestaDTO> getDfip() {
        return dfip;
    }

    public void setDfip(List<DetailFactureIndivPrestaDTO> dfip) {
        this.dfip = dfip;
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

    public TypeBeneficiaireDTO getTypeBeneficiaire() {
        return typeBeneficiaire;
    }

    public void setTypeBeneficiaire(TypeBeneficiaireDTO typeBeneficiaire) {
        this.typeBeneficiaire = typeBeneficiaire;
    }

    public List<PrestationChoisieDto> getPrestationsChoisies() {
        return prestationsChoisies;
    }

    public void setPrestationsChoisies(List<PrestationChoisieDto> prestationsChoisies) {
        this.prestationsChoisies = prestationsChoisies;
    }

    

    public List<ForfaitChoisiDTO> getForfaitsChoisis() {
        return forfaitsChoisis;
    }

    public void setForfaitsChoisis(List<ForfaitChoisiDTO> forfaitsChoisis) {
        this.forfaitsChoisis = forfaitsChoisis;
    }

    public TypeFacturation getTypeFacturation() {
        return typeFacturation;
    }

    public void setTypeFacturation(TypeFacturation typeFacturation) {
        this.typeFacturation = typeFacturation;
    }

    @Override
    public String toString() {
        return "FactureIndivUdamAvecDetailDTO [assureur=" + assureur + ", client=" + client + ", dfif=" + dfif + ", dfip=" + dfip + ", fi=" + fi
                + ", infosFacture=" + infosFacture + ", forfaitsChoisis=" + forfaitsChoisis + ", prestationsChoisies=" + prestationsChoisies
                + ", typeBeneficiaire=" + typeBeneficiaire + ", userInfos=" + userInfos  + ", typeFacturation=" + typeFacturation + "]";
    }

}
