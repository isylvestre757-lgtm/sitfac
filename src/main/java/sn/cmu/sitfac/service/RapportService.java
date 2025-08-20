package sn.cmu.sitfac.service;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import sn.cmu.sitfac.repository.FactureGlobaleRepository;
import sn.cmu.sitfac.repository.FactureIndividuelRepository;
import sn.cmu.sitfac.service.dto.FactureGlobaleDTO;
import sn.cmu.sitfac.service.dto.RapportRegionalDTO;
import sn.cmu.sitfac.service.dto.RapportTypeBeneficiaireDTO;
import sn.cmu.sitfac.service.mapper.FactureGlobaleMapper;
import sn.cmu.sitfac.service.mapper.FactureIndividuelMapper;

/**
 * RapportNationalService
 */
/**
 * Service Implementation for managing.
 */
@Service
@Transactional
public class RapportService { 

    private final Logger log = LoggerFactory.getLogger(RapportService.class);

    private final FactureIndividuelRepository factureIndividuelRepository;

    private final FactureIndividuelMapper factureIndividuelMapper;


    private final FactureGlobaleRepository factureGlobaleRepository;

    private final FactureGlobaleMapper factureGlobaleMapper;
   


     


    

    @Transactional(readOnly = true)
    public List<RapportRegionalDTO>  getRapportNationalRM(Long assureurId)
    {
        return factureGlobaleRepository.getRapportPrestataire(assureurId);
       
    }

    @Transactional(readOnly = true)
    public List<RapportRegionalDTO>  getRapportDetailByPrestataire(Long assureurId,Long prestataireId)
    {
        return factureGlobaleRepository.getRapportDetailByPrestataire(assureurId,prestataireId);
    }
       

    @Transactional(readOnly = true)
    public RapportTypeBeneficiaireDTO  getRapportByTypeBeneficiaire(Long assureurId,Long prestataireId,Long typeBeneficiaireId)
    {
        return factureGlobaleRepository.getRapportByTypeBeneficiaire(assureurId,prestataireId,typeBeneficiaireId);
       
    }

    public RapportService(FactureIndividuelRepository factureIndividuelRepository,
            FactureIndividuelMapper factureIndividuelMapper, FactureGlobaleRepository factureGlobaleRepository,
            FactureGlobaleMapper factureGlobaleMapper) {
        this.factureIndividuelRepository = factureIndividuelRepository;
        this.factureIndividuelMapper = factureIndividuelMapper;
        this.factureGlobaleRepository = factureGlobaleRepository;
        this.factureGlobaleMapper = factureGlobaleMapper;
    }
}