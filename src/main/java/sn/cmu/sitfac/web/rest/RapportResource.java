 package sn.cmu.sitfac.web.rest;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
 
 

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

 
import sn.cmu.sitfac.config.ApplicationProperties;
import sn.cmu.sitfac.service.RapportService;
 
import sn.cmu.sitfac.service.dto.MutuelleDTO;
import sn.cmu.sitfac.service.dto.PrestataireDTO;
import sn.cmu.sitfac.service.dto.RapportPerNiveauDTO;
import sn.cmu.sitfac.service.dto.RapportRegionalDTO;
import sn.cmu.sitfac.service.dto.RapportTypeBeneficiaireDTO;
import sn.cmu.sitfac.service.dto.TypeBeneficiaireDTO;

 



/**
  * RapportNationalResource
  * *
 * REST controller for managing RapportNationalResource.
 */
@RestController
@RequestMapping("/api")
 public class RapportResource {
    private final Logger log = LoggerFactory.getLogger(RapportResource.class);
    public static final String AUTHORIZATION_HEADER = "Authorization";

    @Autowired
    private HttpServletRequest request;  

    @Autowired
    ApplicationProperties applicationProperties;

    
    private final RapportService rapportService;

    public RapportResource(RapportService rapportService) {
        this.rapportService = rapportService;
    }
      

    @GetMapping(value="rapport/regional")
    public List<RapportRegionalDTO> getMethodName(@RequestParam(value = "structureId") Long structureId) {

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        
        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"+ structureId,HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        MutuelleDTO assureur=responseEntityAssureur.getBody(); 
        log.debug("REST request to get all RapportNationaux");
        log.info("URL ::::::  "+applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"+ structureId);
        List<RapportRegionalDTO> rapportRegionalDTOs= this.rapportService.getRapportNationalRM(assureur.getId());
        List<RapportRegionalDTO> rapportRegionalsComplet=new ArrayList<RapportRegionalDTO>();
        for(RapportRegionalDTO rapport: rapportRegionalDTOs)
        {
            PrestataireDTO prestataire = new PrestataireDTO();
	                      ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
	                                      applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
	                                                      + rapport.getPrestataireId(),
	                                      HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
	                      prestataire = responseEntityPrestataire.getBody();
                          rapport.setPrestataire(prestataire); 
                          rapport.setPyramideSanitaireId(prestataire.getPyramideSanitaireId());
           
                          Long nbrMoisTotal=0L;
                          Double mntTotal=0D;
                           

           RapportTypeBeneficiaireDTO rapportTypeBeneficiaireDTO = null;

           List<RapportRegionalDTO> rapportDetailDTOs= this.rapportService.getRapportDetailByPrestataire(assureur.getId(),rapport.getPrestataireId());
           for(RapportRegionalDTO rapportDetail: rapportDetailDTOs)
           {


                    if(assureur!=null && rapportDetail.getPrestataireId()!=null && rapportDetail.getTypeBeneficiaireId()!=null)
                    {
                    
                                rapportTypeBeneficiaireDTO= this.rapportService.getRapportByTypeBeneficiaire(assureur.getId(), rapportDetail.getPrestataireId(),rapportDetail.getTypeBeneficiaireId());
                                    
                                TypeBeneficiaireDTO typeBeneficiaire=null;
                                try {
                                    ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(applicationProperties.getRestUrlGestam() + "/api/type-beneficiaires/"+rapportDetail.getTypeBeneficiaireId(),HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
                                    typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();          
                                    rapport.setTypeBeneficiaire(typeBeneficiaire);
                                } catch (Exception e) {
                                    //TODO: handle exception
                                }
                               

                                if(typeBeneficiaire!=null)
                                {
                                                    // SI SESAME  
                                        if(typeBeneficiaire.getCode().contains("SESAME"))
                                        {
                                            
                                            rapport.setNombreMoisSesame(rapportTypeBeneficiaireDTO.getNombreMois());
                                            rapport.setMontantSesame(rapportTypeBeneficiaireDTO.getMontant());
                
                                            nbrMoisTotal=nbrMoisTotal+rapport.getNombreMoisSesame();
                                            mntTotal=mntTotal+rapport.getMontantSesame();
                
                                        }else if(typeBeneficiaire.getCode().contains("CESARIENNE"))
                                                {
                                                    rapport.setNombreMoisCesarienne(rapportTypeBeneficiaireDTO.getNombreMois());
                                                    rapport.setMontantCesarienne(rapportTypeBeneficiaireDTO.getMontant());
                
                                                    nbrMoisTotal=nbrMoisTotal+rapport.getNombreMoisCesarienne();
                                                    mntTotal=mntTotal+rapport.getMontantCesarienne();
                
                                                }else if(typeBeneficiaire.getCode().contains("0A5ANS"))
                                                    {
                                                        rapport.setNombreMois0A5ans(rapportTypeBeneficiaireDTO.getNombreMois());
                                                        rapport.setMontant0A5ans(rapportTypeBeneficiaireDTO.getMontant());
                
                                                        nbrMoisTotal=nbrMoisTotal+rapport.getNombreMois0A5ans();
                                                        mntTotal=mntTotal+rapport.getMontant0A5ans();
                
                                                    }else if(typeBeneficiaire.getCode().contains("DIALYSE"))
                                                            {
                                                                rapport.setNombreMoisDialyse(rapportTypeBeneficiaireDTO.getNombreMois());
                                                                rapport.setMontantDialyse(rapportTypeBeneficiaireDTO.getMontant());
                
                                                                nbrMoisTotal=nbrMoisTotal+rapport.getNombreMoisDialyse();
                                                                mntTotal=mntTotal+rapport.getMontantDialyse();
                                                            }
                
                                                            
                                                            rapport.setNombreMoisTotalAnnee(nbrMoisTotal); 
                                                            rapport.setMontantTotalAnnee(mntTotal);          

                                }
                                
                                                  
                              
                }
              
           }
           
           rapportRegionalsComplet.add(rapport);

        }

 
           
        return rapportRegionalsComplet ; 
    }
    


    @GetMapping(value="rapport/regional/niveau")
    public List<RapportPerNiveauDTO> getRegionPerNiveau(@RequestParam(value = "structureId") Long structureId) {

        // RECUPERER LES STRUCTURES CORRESPONDANTES
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        String bearerToken = request.getHeader(AUTHORIZATION_HEADER);
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.add(AUTHORIZATION_HEADER, bearerToken);
        
        HttpEntity<MutuelleDTO> requestEntityMutuelle = new HttpEntity<>(headers);
        HttpEntity<PrestataireDTO> requestEntityPrestataire = new HttpEntity<>(headers);
        HttpEntity<TypeBeneficiaireDTO> requestEntityTypeBeneficiaire = new HttpEntity<>(headers);
        ResponseEntity<MutuelleDTO> responseEntityAssureur = restTemplate.exchange(applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"+ structureId,HttpMethod.GET, requestEntityMutuelle, MutuelleDTO.class);
        MutuelleDTO assureur=responseEntityAssureur.getBody(); 
        log.debug("REST request to get all RapportNationaux");
        log.info("URL ::::::  "+applicationProperties.getRestUrlAdmin() + "/api/mutuelles/structure/"+ structureId);
        List<RapportRegionalDTO> rapportRegionalDTOs= this.rapportService.getRapportNationalRM(assureur.getId());
        List<RapportRegionalDTO> rapportRegionalsComplet=new ArrayList<RapportRegionalDTO>();
        for(RapportRegionalDTO rapport: rapportRegionalDTOs)
        {
            PrestataireDTO prestataire = new PrestataireDTO();
	                      ResponseEntity<PrestataireDTO> responseEntityPrestataire = restTemplate.exchange(
	                                      applicationProperties.getRestUrlAdmin() + "/api/prestataires/"
	                                                      + rapport.getPrestataireId(),
	                                      HttpMethod.GET, requestEntityPrestataire, PrestataireDTO.class);
	                      prestataire = responseEntityPrestataire.getBody();
                          rapport.setPrestataire(prestataire); 
                          rapport.setPyramideSanitaireId(prestataire.getPyramideSanitaire().getId());
           
                          Long nbrMoisTotal=0L;
                          Double mntTotal=0D;
                           

           RapportTypeBeneficiaireDTO rapportTypeBeneficiaireDTO = null;

           List<RapportRegionalDTO> rapportDetailDTOs= this.rapportService.getRapportDetailByPrestataire(assureur.getId(),rapport.getPrestataireId());
           for(RapportRegionalDTO rapportDetail: rapportDetailDTOs)
           {


                    if(assureur!=null && rapportDetail.getPrestataireId()!=null && rapportDetail.getTypeBeneficiaireId()!=null)
                    {

                         

                                        rapportTypeBeneficiaireDTO= this.rapportService.getRapportByTypeBeneficiaire(assureur.getId(), rapportDetail.getPrestataireId(),rapportDetail.getTypeBeneficiaireId());
                                                
                                        TypeBeneficiaireDTO typeBeneficiaire=null;                                         
                                        
                                        try {
                                            ResponseEntity<TypeBeneficiaireDTO> responseEntityTypeBeneficiaire = restTemplate.exchange(applicationProperties.getRestUrlGestam() + "/api/type-beneficiaires/"+rapportDetail.getTypeBeneficiaireId(),HttpMethod.GET, requestEntityTypeBeneficiaire, TypeBeneficiaireDTO.class);
                                            typeBeneficiaire = responseEntityTypeBeneficiaire.getBody();          
                                            rapport.setTypeBeneficiaire(typeBeneficiaire);
                                        } catch (Exception e) {
                                            //TODO: handle exception
                                        }
                                      
                                        if(typeBeneficiaire!=null)
                                        {
                                                                    // SI SESAME  
                                            if(typeBeneficiaire.getCode().contains("SESAME"))
                                            {
                                                
                                                rapport.setNombreMoisSesame(rapportTypeBeneficiaireDTO.getNombreMois());
                                                rapport.setMontantSesame(rapportTypeBeneficiaireDTO.getMontant());
                    
                                                nbrMoisTotal=nbrMoisTotal+rapport.getNombreMoisSesame();
                                                mntTotal=mntTotal+rapport.getMontantSesame();
                    
                                            }else if(typeBeneficiaire.getCode().contains("CESARIENNE"))
                                                    {
                                                        rapport.setNombreMoisCesarienne(rapportTypeBeneficiaireDTO.getNombreMois());
                                                        rapport.setMontantCesarienne(rapportTypeBeneficiaireDTO.getMontant());
                    
                                                        nbrMoisTotal=nbrMoisTotal+rapport.getNombreMoisCesarienne();
                                                        mntTotal=mntTotal+rapport.getMontantCesarienne();
                    
                                                    }else if(typeBeneficiaire.getCode().contains("0A5ANS"))
                                                        {
                                                            rapport.setNombreMois0A5ans(rapportTypeBeneficiaireDTO.getNombreMois());
                                                            rapport.setMontant0A5ans(rapportTypeBeneficiaireDTO.getMontant());
                    
                                                            nbrMoisTotal=nbrMoisTotal+rapport.getNombreMois0A5ans();
                                                            mntTotal=mntTotal+rapport.getMontant0A5ans();
                    
                                                        }else if(typeBeneficiaire.getCode().contains("DIALYSE"))
                                                                {
                                                                    rapport.setNombreMoisDialyse(rapportTypeBeneficiaireDTO.getNombreMois());
                                                                    rapport.setMontantDialyse(rapportTypeBeneficiaireDTO.getMontant());
                    
                                                                    nbrMoisTotal=nbrMoisTotal+rapport.getNombreMoisDialyse();
                                                                    mntTotal=mntTotal+rapport.getMontantDialyse();
                                                                }
                    
                                                                
                                                                rapport.setNombreMoisTotalAnnee(nbrMoisTotal); 
                                                                rapport.setMontantTotalAnnee(mntTotal);                                         
                            

                                        }
                                                                     
                              
                }
              
           }
           
           rapportRegionalsComplet.add(rapport);

        }


        Map<Long, List<RapportRegionalDTO>> mapRapportRegionalsCompletPerNiveau = rapportRegionalsComplet.stream()
        .collect(Collectors.groupingBy(RapportRegionalDTO::getPyramideSanitaireId));     
        
        Iterator itr = mapRapportRegionalsCompletPerNiveau.values().iterator();
        List<RapportPerNiveauDTO> rapportPerNiveaux=new ArrayList<RapportPerNiveauDTO>();
        while(itr.hasNext()) 
        {
            List<RapportRegionalDTO> listrapportPerNiveau= (List<RapportRegionalDTO>) itr.next();
                System.out.println(" PYRAMIDE :::::::::::::::: " +listrapportPerNiveau.size() );

                 
                RapportPerNiveauDTO rapportPerNiveau= new RapportPerNiveauDTO();
                rapportPerNiveau.setPyramideSanitaire(listrapportPerNiveau.get(0).getPrestataire().getPyramideSanitaire());
                rapportPerNiveau.setRapportRegionaux(listrapportPerNiveau);
                rapportPerNiveaux.add(rapportPerNiveau);
        }
           
        return rapportPerNiveaux ; 
    }
    
     
     
     
 }