package sn.cmu.sitfac.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import sn.cmu.sitfac.domain.FactureIndividuel;
import sn.cmu.sitfac.domain.enumeration.EtatFactureIndiv;
import sn.cmu.sitfac.repository.FactureIndividuelRepository;
import sn.cmu.sitfac.service.dto.*;
import sn.cmu.sitfac.service.mapper.DetailFactureIndivPrestaMapper;
import sn.cmu.sitfac.service.mapper.FactureIndividuelMapper;
import sn.cmu.sitfac.service.utils.JasperReportsUtils;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

/**
 * Service Implementation for managing FactureIndividuel.
 */
@Service
@Transactional
public class FactureIndividuelService {

    private final Logger log = LoggerFactory.getLogger(FactureIndividuelService.class);

    private final FactureIndividuelRepository factureIndividuelRepository;

    private final FactureIndividuelMapper factureIndividuelMapper;

    private final DetailFactureIndivPrestaMapper detailFactureIndivPrestaMapper;

    private final String report_template = "/report/GESTASM-facture.jrxml";

    public FactureIndividuelService(FactureIndividuelRepository factureIndividuelRepository,
            FactureIndividuelMapper factureIndividuelMapper,
            DetailFactureIndivPrestaMapper detailFactureIndivPrestaMapper) {
        this.factureIndividuelRepository = factureIndividuelRepository;
        this.factureIndividuelMapper = factureIndividuelMapper;
        this.detailFactureIndivPrestaMapper = detailFactureIndivPrestaMapper;
    }

    /**
     * Save a factureIndividuel.
     *
     * @param factureIndividuelDTO the entity to save
     * @return the persisted entity
     */
    public FactureIndividuelDTO save(FactureIndividuelDTO factureIndividuelDTO) {
        log.debug("Request to save FactureIndividuel : {}", factureIndividuelDTO);
        FactureIndividuel factureIndividuel = factureIndividuelMapper.toEntity(factureIndividuelDTO);
        factureIndividuel = factureIndividuelRepository.save(factureIndividuel);
        return factureIndividuelMapper.toDto(factureIndividuel);
    }

    /**
     * Get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findAll(Pageable pageable) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.findAll(pageable).map(factureIndividuelMapper::toDto);
    }

    /**
     * Get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> getAllFactureIndividuelgeneres(Pageable pageable, Long assureurId) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.getAllFactureIndividuelgeneres(pageable, assureurId)
                .map(factureIndividuelMapper::toDto);
    }

    /**
     * Get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findAllFacturesByPersonnePhysiquePag(Pageable pageable, Long benficiaireId) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.findAllFacturesByPersonnePhysiquePag(pageable, benficiaireId)
                .map(factureIndividuelMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> getAllFactureIndividuelgeneresGratuit(Pageable pageable) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.getAllFactureIndividuelgeneresGratuit(pageable)
                .map(factureIndividuelMapper::toDto);
    }

    /**
     * Get all the factureIndividuels.
     *
     * @param idFactIndiv the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<DetailFactureIndivPrestaDTO> getDetailFactureIndivPrestaByID(Pageable pageable, Long idFactIndiv) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.getDetailFactureIndivPrestaByID(pageable, idFactIndiv)
                .map(detailFactureIndivPrestaMapper::toDto);
    }

    /**
     * Get all the factureIndividuels.
     *
     * @param idFactIndiv the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureIndividuel> findByNumero(String numero, EtatFactureIndiv etat) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.findByNumero(numero, etat);

    }

    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findByMulticritere(String numero,
            Long localisation,
            Long typeStructure,
            LocalDate datefacture,
            EtatFactureIndiv etat, Pageable pageable) {

        Specification spec = new Specification<FactureIndividuel>() {
            @Override
            public Predicate toPredicate(Root<FactureIndividuel> root, CriteriaQuery<?> query,
                    CriteriaBuilder criteriaBuilder) {
                List<Predicate> predicates = new ArrayList<>();

                if (typeStructure != 0) {
                    log.debug("typeStructureId: {}", typeStructure);
                    predicates.add(
                            criteriaBuilder.and(criteriaBuilder.equal(root.get("idTypeStructure"), typeStructure)));
                }

                if (localisation != 0) {
                    log.debug("typeStructureId: {}", localisation);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("idRegion"), localisation)));
                }

                if (!numero.equals("")) {
                    log.debug("numeroFactureGlobale: {}", numero);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("numero"), numero)));
                }

                if (datefacture != null) {
                    log.debug("numeroFactureGlobale: {}", datefacture);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("datePrestation"), datefacture)));
                }

                if (etat != null) {
                    log.debug("etat: {}", etat);
                    predicates.add(criteriaBuilder.and(criteriaBuilder.equal(root.get("etat"), etat)));
                }

                return criteriaBuilder.and(predicates.toArray(new Predicate[predicates.size()]));
            }
        };

        Page<FactureIndividuel> page = factureIndividuelRepository.findAll(spec, pageable);

        page.getTotalElements(); // get total elements
        page.getTotalPages();
        log.debug("Request to get all FactureIndividuels");
        return page.map(factureIndividuelMapper::toDto);

    }

    /**
     * Get one factureIndividuel by id.
     *
     * @param id the id of the entity
     * @return the entity
     */
    @Transactional(readOnly = true)
    public Optional<FactureIndividuelDTO> findOne(Long id) {
        log.debug("Request to get FactureIndividuel : {}", id);
        return factureIndividuelRepository.findById(id).map(factureIndividuelMapper::toDto);
    }

    /**
     * Delete the factureIndividuel by id.
     *
     * @param id the id of the entity
     */
    public void delete(Long id) {
        log.debug("Request to delete FactureIndividuel : {}", id);
        factureIndividuelRepository.deleteById(id);
    }

    public void generateReport(Map<String, String> parameters, String fileName1) throws IOException {
        Calendar today = Calendar.getInstance();
        String number = Integer.toString(today.get(Calendar.HOUR)) + Integer.toString(today.get(Calendar.MINUTE))
                + Integer.toString(today.get(Calendar.SECOND));
        String fileName = "Facture_" + fileName1 + number;
        File pdfFile = File.createTempFile(fileName, ".pdf");
        String filePath = pdfFile.getAbsolutePath();
        // setter colonnes chemin fichier
        log.info(String.format("facture pdf path : %s", filePath));
        // String pathPdf = "src/main/resources/report/factures/facture.pdf";
        try (FileOutputStream pos = new FileOutputStream(pdfFile)) {
            // chargement template facture jrxml
            final JasperReport report = loadTemplate();

            // empty datasource
            final JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(
                    Collections.singletonList("Facture"));

            // Generer PDF
            JasperReportsUtils.renderAsPdf(report, parameters, dataSource, pos);

        } catch (final Exception e) {
            log.error(String.format("Erreur creation PDF: %s", e));
        }
    }

    private JasperReport loadTemplate() throws JRException {

        log.info(String.format("report template path : %s", report_template));

        final InputStream reportInputStream = (InputStream) getClass().getResourceAsStream(report_template);
        final JasperDesign jasperDesign = JRXmlLoader.load(reportInputStream);
        return JasperCompileManager.compileReport(jasperDesign);
    }

    /**
     * Get all the factureIndividuels By Structure and motCles.
     *
     * @param structureId,motCles,dateDebut,dateFin
     * @return MntTotal
     */
    public MontantsTotauxFactureIndivDto getMntByStructureAndMotcles(Long structureId, Instant dateDebut,
            Instant dateFin, List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece,
            Long assureur, String natureFacture, String etat, String serviceTraitant) {
        log.debug("Request to get MntTotal of factureIndividuels By structure and mot-cles : {}", structureId);
        return factureIndividuelRepository.getMntByStructureAndMotcles(structureId, dateDebut, dateFin,
                idsPersonnePhysique, telAccompagnant, typePiece, piece, assureur, natureFacture, etat, serviceTraitant);
    }

    /**
     * Get all the factureIndividuels By Structure and motCles.
     *
     * @param structureId,motCles,dateDebut,dateFin,pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findByStructureAndMotcles(Long structureId, Instant dateDebut, Instant dateFin,
            List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long assureur,
            String natureFacture, String etat, String serviceTraitant, Pageable pageable) {
        log.debug("Request to get All of factureIndividuels By structure and mot-cles");
        return factureIndividuelRepository
                .findByStructureAndMotcles(structureId, dateDebut, dateFin, idsPersonnePhysique, telAccompagnant,
                        typePiece, piece, assureur, natureFacture, etat, serviceTraitant, pageable)
                .map(factureIndividuelMapper::toDto);
    }

    public List<FactureIndividuelDTO> findFactureIndividuelsByPestataireAndPeriode(Long prestataireId, Long assureurId,
            LocalDate fromDate, LocalDate toDate, EtatFactureIndiv etat) {
        return factureIndividuelRepository
                .getFactureIndividuelsNotTraited(prestataireId, assureurId, fromDate, toDate, etat).stream()
                .map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    public List<FactureIndividuelDTO> findAllFacturesByPersonnePhysique(Long beneficiaireId) {
        return factureIndividuelRepository
                .findAllFacturesByPersonnePhysique(beneficiaireId).stream()
                .map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * Get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findAllByFactureGlobale(Pageable pageable, Long factureGlobaleId) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.findAllByFactureGlobale(pageable, factureGlobaleId)
                .map(factureIndividuelMapper::toDto);
    }

    /**
     * Get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findAllByFactureGlobaleUdam(Pageable pageable, Long factureGlobaleId) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.findAllByFactureGlobaleUdam(pageable, factureGlobaleId)
                .map(factureIndividuelMapper::toDto);
    }

    /**
     * Get all the factureIndividuels.
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findAllByFactureGlobaleudam(Pageable pageable, Long factureGlobaleId) {
        log.debug("Request to get all FactureIndividuels");
        return factureIndividuelRepository.findAllByFactureGlobaleudam(pageable, factureGlobaleId)
                .map(factureIndividuelMapper::toDto);
    }

    /**
     * Get all the FactureIndividuels By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobaleDTO> prepareFactureGlobalesByPrestataire(Long prestataireId, LocalDate fromDate,
            LocalDate toDate) {
        log.debug("Request to get all FactureIndividuels by prestataireId");
        List<Object> listObjects = factureIndividuelRepository.prepareFactureGlobalesByPrestataire(prestataireId,
                fromDate, toDate);
        List<FactureGlobaleDTO> listFactureGlobales = new ArrayList<FactureGlobaleDTO>();

        for (Object obj : listObjects) {
            FactureGlobaleDTO factureGlobale = new FactureGlobaleDTO();
            Object[] row = (Object[]) obj;

            System.out.println("Assureur = " + row[0]);
            System.out.println("Montant = " + row[1]);
            System.out.println("Tiers Payant = " + row[2]);
            System.out.println("Ticket Moderateur = " + row[3]);

            factureGlobale.setAssureurId(Long.parseLong(String.valueOf(row[0])));
            factureGlobale.setMontant(Double.parseDouble(String.valueOf(row[1])));
            factureGlobale.setTiersPayant(Double.parseDouble(String.valueOf(row[2])));
            factureGlobale.setTicketModerateur(Double.parseDouble(String.valueOf(row[3])));

            factureGlobale.setPrestataireId(prestataireId);

            List<Long> listPatients = factureIndividuelRepository.findPatientsByPrestataireAndAssureur(
                    factureGlobale.getAssureurId(), factureGlobale.getPrestataireId(), fromDate, toDate);
            factureGlobale.setNbrPatient(listPatients.size());

            List<FactureIndividuelDTO> listFacturesChampReduit = new ArrayList<FactureIndividuelDTO>();
            List<FactureIndividuelDTO> listFactures = factureIndividuelRepository
                    .findFacturesNotTraitedByPrestataireAndAssureur(factureGlobale.getAssureurId(),
                            factureGlobale.getPrestataireId(), fromDate, toDate)
                    .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
            factureGlobale.setNbrFacturesIndiv(listFactures.size());
            if (!listFactures.isEmpty()) {
                factureGlobale.setNbrFacturesIndiv(listFactures.size());

                FactureIndividuelDTO factureChampReduit = new FactureIndividuelDTO();
                for (FactureIndividuelDTO factureIndividuelDTO : listFactures) {
                    factureChampReduit = new FactureIndividuelDTO();
                    factureChampReduit.setId(factureIndividuelDTO.getId());
                    listFacturesChampReduit.add(factureChampReduit);
                }
            }

            // factureGlobale.setListFacturesIndivs(listFactures);
            factureGlobale.setListFacturesIndivs(listFacturesChampReduit);
            listFactureGlobales.add(factureGlobale);

        }
        return listFactureGlobales;
    }

    /**
     * Get all the FactureIndividuels By Structure. PAGE
     *
     * @param fromDate the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobaleDTO> prepareValidFactureGlobalesByPrestataire(Long prestataireId, LocalDate fromDate,
            LocalDate toDate) {
        log.debug("Request to get all FactureIndividuels by prestataireId");
        List<Object> listObjects = factureIndividuelRepository.prepareValidFactureGlobalesByPrestataire(prestataireId,
                fromDate, toDate);
        List<FactureGlobaleDTO> listFactureGlobales = new ArrayList<FactureGlobaleDTO>();
        log.debug("TESTTTTTTTE : {}", listObjects);
        for (Object obj : listObjects) {
            FactureGlobaleDTO factureGlobale = new FactureGlobaleDTO();
            Object[] row = (Object[]) obj;

            System.out.println("Assureur = " + row[0]);
            System.out.println("Montant = " + row[1]);
            System.out.println("Tiers Payant = " + row[2]);
            System.out.println("Ticket Moderateur = " + row[3]);

            factureGlobale.setAssureurId(Long.parseLong(String.valueOf(row[0])));
            factureGlobale.setMontant(Double.parseDouble(String.valueOf(row[1])));
            factureGlobale.setTiersPayant(Double.parseDouble(String.valueOf(row[2])));
            factureGlobale.setTicketModerateur(Double.parseDouble(String.valueOf(row[3])));

            factureGlobale.setPrestataireId(prestataireId);

            List<Long> listPatients = factureIndividuelRepository.findValidPatientsByPrestataireAndAssureur(
                    factureGlobale.getAssureurId(), factureGlobale.getPrestataireId(), fromDate, toDate);
            factureGlobale.setNbrPatient(listPatients.size());

            List<FactureIndividuelDTO> listFacturesChampReduit = new ArrayList<FactureIndividuelDTO>();
            List<FactureIndividuelDTO> listFactures = factureIndividuelRepository
                    .findValidFacturesNotTraitedByPrestataireAndAssureur(factureGlobale.getAssureurId(),
                            factureGlobale.getPrestataireId(), fromDate, toDate)
                    .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
            factureGlobale.setNbrFacturesIndiv(listFactures.size());
            if (!listFactures.isEmpty()) {
                factureGlobale.setNbrFacturesIndiv(listFactures.size());

                FactureIndividuelDTO factureChampReduit = new FactureIndividuelDTO();
                for (FactureIndividuelDTO factureIndividuelDTO : listFactures) {
                    factureChampReduit = new FactureIndividuelDTO();
                    factureChampReduit.setId(factureIndividuelDTO.getId());
                    listFacturesChampReduit.add(factureChampReduit);
                }
            }

            // factureGlobale.setListFacturesIndivs(listFactures);
            factureGlobale.setListFacturesIndivs(listFacturesChampReduit);
            listFactureGlobales.add(factureGlobale);

        }
        return listFactureGlobales;
    }

    /**
     * Get all the FactureIndividuels By Structure
     *
     * @param FactureIndividuelDTO
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureIndividuelDTO> getFactureIndividuellesRegenereesByPrestataire(Long prestataireId, Long asureurId,
            LocalDate fromDate,
            LocalDate toDate) {
        return factureIndividuelRepository
                .findValidFacturesNotTraitedByPrestataireAndAssureur(asureurId, prestataireId, fromDate, toDate)
                .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    ///////////////////////////// pour udam/////////////////////////////////

    /**
     * Get all the FactureIndividuels By Structure
     *
     * @param FactureIndividuelDTO
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureIndividuelDTO> getFactureIndividuellesRegenereesByPrestataireUdam(Long prestataireId,
            Long asureurId,
            LocalDate fromDate,
            LocalDate toDate) {

        return factureIndividuelRepository
                .findValidFacturesNotTraitedByPrestataireAndAssureurUdam(asureurId, prestataireId, fromDate, toDate)
                .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Transactional(readOnly = true)
    public List<FactureIndividuelDTO> findValidFacturesNotTraitedByTypeBeneficiaireUdam(Long typeBeneficiaireId,
            Long prestataireId, Long assureurId, LocalDate fromDate, LocalDate toDate) {
        List<FactureIndividuelDTO> listFacturesChampReduit = new ArrayList<FactureIndividuelDTO>();
        List<FactureIndividuelDTO> listFactures = factureIndividuelRepository
                .findValidFacturesNotTraitedByTypeBeneficiaireUdam(typeBeneficiaireId, prestataireId, assureurId,
                        fromDate,
                        toDate)
                .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
        if (!listFactures.isEmpty()) {

            FactureIndividuelDTO factureChampReduit = new FactureIndividuelDTO();
            for (FactureIndividuelDTO factureIndividuelDTO : listFactures) {
                factureChampReduit = new FactureIndividuelDTO();
                factureChampReduit.setId(factureIndividuelDTO.getId());
                listFacturesChampReduit.add(factureChampReduit);
            }
        }

        return listFacturesChampReduit;
    }

    //////////////////////////////// fin////////////////////////////////////

    /**
     * Get all the FactureIndividuels Group By TypeBeneficiaire
     *
     * @param prestataireId
     * @return the list of entities
     */
    /*
     * @Transactional(readOnly = true)
     * public List<FactureIndividuelDTO>
     * getFactureIndividuellesRegenereesGroupByTypeBeneficiaire(Long prestataireId,
     * LocalDate fromDate,
     * LocalDate toDate) {
     * log.
     * debug("Request to get all FactureIndividuels Regenerees Group By TypeBeneficiaire"
     * );
     * List<Object> listObjects = factureIndividuelRepository
     * .prepareValidFactureGlobalesGroupByTypeBeneficiaire(prestataireId, fromDate,
     * toDate);
     * List<FactureGlobaleDTO> listFactureGlobales = new
     * ArrayList<FactureGlobaleDTO>();
     *
     * for (Object obj : listObjects) {
     * FactureGlobaleDTO factureGlobale = new FactureGlobaleDTO();
     * Object[] row = (Object[]) obj;
     *
     * System.out.println("Assureur = " + row[0]);
     * System.out.println("Type Beneficiaire = " + row[1]);
     * System.out.println("Montant = " + row[2]);
     * System.out.println("Tiers Payant = " + row[3]);
     * System.out.println("Ticket Moderateur = " + row[4]);
     *
     * factureGlobale.setAssureurId(Long.parseLong(String.valueOf(row[0])));
     * factureGlobale.setTypeBeneficiaireId(Long.parseLong(String.valueOf(row[1])));
     * factureGlobale.setMontant(Double.parseDouble(String.valueOf(row[2])));
     * factureGlobale.setTiersPayant(Double.parseDouble(String.valueOf(row[3])));
     * factureGlobale.setTicketModerateur(Double.parseDouble(String.valueOf(row[4]))
     * );
     *
     * factureGlobale.setPrestataireId(prestataireId);
     *
     * listFactureGlobales.add(factureGlobale);
     *
     * }
     * return listFactureGlobales;
     * }
     */

    /**
     * Get all the FactureIndividuels By Structure. PAGE
     *
     * @param fromDate the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobaleDTO> prepareValidFactureGlobalesByPrestataireWithRejet(Long prestataireId,
            LocalDate fromDate,
            LocalDate toDate) {
        log.debug("Request to get all FactureIndividuels by prestataireId");
        List<Object> listObjects = factureIndividuelRepository.prepareValidFactureGlobalesByPrestataire(prestataireId,
                fromDate, toDate);
        List<FactureGlobaleDTO> listFactureGlobales = new ArrayList<FactureGlobaleDTO>();
        log.debug("TESTTTTTTTE : {}", listObjects);
        for (Object obj : listObjects) {
            FactureGlobaleDTO factureGlobale = new FactureGlobaleDTO();
            Object[] row = (Object[]) obj;

            System.out.println("Assureur = " + row[0]);
            System.out.println("Montant = " + row[1]);
            System.out.println("Tiers Payant = " + row[2]);
            System.out.println("Ticket Moderateur = " + row[3]);

            factureGlobale.setAssureurId(Long.parseLong(String.valueOf(row[0])));
            factureGlobale.setMontant(Double.parseDouble(String.valueOf(row[1])));
            factureGlobale.setTiersPayant(Double.parseDouble(String.valueOf(row[2])));
            factureGlobale.setTicketModerateur(Double.parseDouble(String.valueOf(row[3])));

            factureGlobale.setPrestataireId(prestataireId);

            List<Long> listPatients = factureIndividuelRepository.findValidPatientsByPrestataireAndAssureur(
                    factureGlobale.getAssureurId(), factureGlobale.getPrestataireId(), fromDate, toDate);
            factureGlobale.setNbrPatient(listPatients.size());

            List<FactureIndividuelDTO> listFacturesChampReduit = new ArrayList<FactureIndividuelDTO>();
            List<FactureIndividuelDTO> listFactures = factureIndividuelRepository
                    .findValidFacturesNotTraitedByPrestataireAndAssureur(factureGlobale.getAssureurId(),
                            factureGlobale.getPrestataireId(), fromDate, toDate)
                    .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
            factureGlobale.setNbrFacturesIndiv(listFactures.size());
            if (!listFactures.isEmpty()) {
                factureGlobale.setNbrFacturesIndiv(listFactures.size());

                FactureIndividuelDTO factureChampReduit = new FactureIndividuelDTO();
                for (FactureIndividuelDTO factureIndividuelDTO : listFactures) {
                    factureChampReduit = new FactureIndividuelDTO();
                    factureChampReduit.setId(factureIndividuelDTO.getId());
                    listFacturesChampReduit.add(factureChampReduit);
                }
            }

            // factureGlobale.setListFacturesIndivs(listFactures);
            factureGlobale.setListFacturesIndivs(listFacturesChampReduit);
            listFactureGlobales.add(factureGlobale);

        }
        return listFactureGlobales;
    }

    /**
     * Get all the FactureIndividuels By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobaleDTO> prepareFactureGlobalesGroupByTypeBeneficiaire(Long prestataireId, LocalDate fromDate,
            LocalDate toDate) {
        log.debug("Request to get all FactureIndividuels by prestataireId");
        List<Object> listObjects = factureIndividuelRepository
                .prepareFactureGlobalesGroupByTypeBeneficiaire(prestataireId, fromDate, toDate);
        List<FactureGlobaleDTO> listFactureGlobales = new ArrayList<FactureGlobaleDTO>();

        for (Object obj : listObjects) {
            FactureGlobaleDTO factureGlobale = new FactureGlobaleDTO();
            Object[] row = (Object[]) obj;

            System.out.println("Assureur = " + row[0]);
            System.out.println("Type Beneficiaire = " + row[1]);
            System.out.println("Montant = " + row[2]);
            System.out.println("Tiers Payant = " + row[3]);
            System.out.println("Ticket Moderateur = " + row[4]);

            factureGlobale.setAssureurId(Long.parseLong(String.valueOf(row[0])));
            factureGlobale.setTypeBeneficiaireId(Long.parseLong(String.valueOf(row[1])));
            factureGlobale.setMontant(Double.parseDouble(String.valueOf(row[2])));
            factureGlobale.setTiersPayant(Double.parseDouble(String.valueOf(row[3])));
            factureGlobale.setTicketModerateur(Double.parseDouble(String.valueOf(row[4])));

            factureGlobale.setPrestataireId(prestataireId);

            listFactureGlobales.add(factureGlobale);

        }
        return listFactureGlobales;
    }

    /**
     * Get all the FactureIndividuels By Structure. PAGE
     *
     * @param pageable the pagination information
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public List<FactureGlobaleDTO> prepareValidFactureGlobalesGroupByTypeBeneficiaire(Long prestataireId,
            LocalDate fromDate,
            LocalDate toDate) {
        log.debug("Request to get all FactureIndividuels by prestataireId");
        List<Object> listObjects = factureIndividuelRepository
                .prepareValidFactureGlobalesGroupByTypeBeneficiaire(prestataireId, fromDate, toDate);
        List<FactureGlobaleDTO> listFactureGlobales = new ArrayList<FactureGlobaleDTO>();

        for (Object obj : listObjects) {
            log.debug("Request obj: {}", obj);
            FactureGlobaleDTO factureGlobale = new FactureGlobaleDTO();
            Object[] row = (Object[]) obj;

            System.out.println("Assureur = " + row[0]);
            System.out.println("Type Beneficiaire = " + row[1]);
            System.out.println("Montant = " + row[2]);
            System.out.println("Tiers Payant = " + row[3]);
            System.out.println("Ticket Moderateur = " + row[4]);

            factureGlobale.setAssureurId(Long.parseLong(String.valueOf(row[0])));
            factureGlobale.setTypeBeneficiaireId(Long.parseLong(String.valueOf(row[1])));
            factureGlobale.setMontant(Double.parseDouble(String.valueOf(row[2])));
            factureGlobale.setTiersPayant(Double.parseDouble(String.valueOf(row[3])));
            factureGlobale.setTicketModerateur(Double.parseDouble(String.valueOf(row[4])));

            log.debug("Request ticketModerateur: {}", factureGlobale.getTicketModerateur());
            factureGlobale.setPrestataireId(prestataireId);

            List<FactureIndividuelDTO> listFacturesChampReduit = new ArrayList<FactureIndividuelDTO>();
            List<FactureIndividuelDTO> listFactures = factureIndividuelRepository
                    .findValidFacturesNotTraitedByTypeBenef(factureGlobale.getTypeBeneficiaireId(),
                            factureGlobale.getPrestataireId(), fromDate, toDate)
                    .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
            factureGlobale.setNbrFacturesIndiv(listFactures.size());

            log.debug("Request listFactures: {}", listFactures);
            if (!listFactures.isEmpty()) {
                factureGlobale.setNbrFacturesIndiv(listFactures.size());

                FactureIndividuelDTO factureChampReduit = new FactureIndividuelDTO();
                for (FactureIndividuelDTO factureIndividuelDTO : listFactures) {
                    factureChampReduit = new FactureIndividuelDTO();
                    factureChampReduit.setId(factureIndividuelDTO.getId());
                    listFacturesChampReduit.add(factureChampReduit);
                }
            }

            if (factureGlobale.getTicketModerateur() == 0) {

                PersonnePhysiqueDTO personnePhysiqueDTO;
                FactureIndivPdfDTO factureIndivPdf = new FactureIndivPdfDTO();
                ObjectMapper mapper = new ObjectMapper();
                List<PersonnePhysiqueDTO> personnePhysiqueDTOs = new ArrayList<>();
                int listPatients = 0;
                for (FactureIndividuelDTO factureIndividuelDTO : listFactures) {
                    try {
                        personnePhysiqueDTO = new PersonnePhysiqueDTO();
                        factureIndivPdf = new FactureIndivPdfDTO();
                        JsonNode rootNode = mapper.readTree(factureIndividuelDTO.getDataObject());
                        JsonNode fiPDFNode = rootNode.path("fiPDF");
                        factureIndivPdf = mapper.treeToValue(fiPDFNode, FactureIndivPdfDTO.class);
                        personnePhysiqueDTO
                                .setNom(new String(factureIndivPdf.getNomAssure()
                                        .getBytes("ISO-8859-15"), "UTF-8"));
                        personnePhysiqueDTO
                                .setPrenom(new String(factureIndivPdf.getPrenomAssure()
                                        .getBytes("ISO-8859-15"), "UTF-8"));
                        personnePhysiqueDTO.setImmatriculation(
                                new String(factureIndivPdf.getInaAssure()
                                        .getBytes("ISO-8859-15"), "UTF-8"));
                        factureIndividuelDTO.setPersonnePhysique(personnePhysiqueDTO);
                        personnePhysiqueDTOs.add(personnePhysiqueDTO);

                        log.debug("Request personnePhysiqueDTO: {}", personnePhysiqueDTO);
                    } catch (Exception e) {
                        // TODO: handle exception
                    }
                }

                Set<String> uniqueNames = new HashSet<>();

                for (PersonnePhysiqueDTO personne : personnePhysiqueDTOs) {
                    String fullName = personne.getNom() + " " + personne.getPrenom() + " "
                            + personne.getImmatriculation();
                    if (uniqueNames.contains(fullName)) {

                        System.out.println("Nom et prénom répétés: " + fullName);
                    } else {

                        uniqueNames.add(fullName);
                        listPatients++;
                        System.out.println("uniqueNames: " + uniqueNames);
                    }
                }
                factureGlobale.setNbrPatient(listPatients);

            } else {
                List<Long> listPatients = factureIndividuelRepository.findValidPatientsByPrestataireAndAssureur(
                        factureGlobale.getAssureurId(), factureGlobale.getPrestataireId(), fromDate, toDate);
                log.debug("Request listPatients: {}", listPatients.size());
                factureGlobale.setNbrPatient(listPatients.size());

            }

            // factureGlobale.setListFacturesIndivs(listFactures);
            factureGlobale.setListFacturesIndivs(listFacturesChampReduit);
            listFactureGlobales.add(factureGlobale);

        }
        return listFactureGlobales;
    }

    @Transactional(readOnly = true)
    public List<Long> findPatientsByTypeBeneficiaire(Long typeBeneficiaireId, Long prestataireId, Long assureurId,
            LocalDate fromDate, LocalDate toDate) {

        return factureIndividuelRepository.findPatientsByTypeBeneficiaire(typeBeneficiaireId, prestataireId, assureurId,
                fromDate, toDate);
    }

    @Transactional(readOnly = true)
    public List<Long> findValidPatientsByTypeBeneficiaire(Long typeBeneficiaireId, Long prestataireId, Long assureurId,
            LocalDate fromDate, LocalDate toDate) {

        return factureIndividuelRepository.findValidPatientsByTypeBeneficiaire(typeBeneficiaireId, prestataireId,
                assureurId,
                fromDate, toDate);
    }

    @Transactional(readOnly = true)
    public List<FactureIndividuelDTO> findFacturesNotTraitedByTypeBeneficiaire(Long typeBeneficiaireId,
            Long prestataireId, Long assureurId, LocalDate fromDate, LocalDate toDate) {
        List<FactureIndividuelDTO> listFacturesChampReduit = new ArrayList<FactureIndividuelDTO>();
        List<FactureIndividuelDTO> listFactures = factureIndividuelRepository
                .findFacturesNotTraitedByTypeBeneficiaire(typeBeneficiaireId, prestataireId, assureurId, fromDate,
                        toDate)
                .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
        if (!listFactures.isEmpty()) {

            FactureIndividuelDTO factureChampReduit = new FactureIndividuelDTO();
            for (FactureIndividuelDTO factureIndividuelDTO : listFactures) {
                factureChampReduit = new FactureIndividuelDTO();
                factureChampReduit.setId(factureIndividuelDTO.getId());
                listFacturesChampReduit.add(factureChampReduit);
            }
        }

        return listFacturesChampReduit;
    }

    @Transactional(readOnly = true)
    public List<FactureIndividuelDTO> findValidFacturesNotTraitedByTypeBeneficiaire(Long typeBeneficiaireId,
            Long prestataireId, Long assureurId, LocalDate fromDate, LocalDate toDate) {
        List<FactureIndividuelDTO> listFacturesChampReduit = new ArrayList<FactureIndividuelDTO>();
        List<FactureIndividuelDTO> listFactures = factureIndividuelRepository
                .findValidFacturesNotTraitedByTypeBeneficiaire(typeBeneficiaireId, prestataireId, assureurId, fromDate,
                        toDate)
                .stream().map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
        if (!listFactures.isEmpty()) {

            FactureIndividuelDTO factureChampReduit = new FactureIndividuelDTO();
            for (FactureIndividuelDTO factureIndividuelDTO : listFactures) {
                factureChampReduit = new FactureIndividuelDTO();
                factureChampReduit.setId(factureIndividuelDTO.getId());
                listFacturesChampReduit.add(factureChampReduit);
            }
        }

        return listFacturesChampReduit;
    }

    @Transactional(readOnly = true)
    public long findTotalPatientByPrestataire(Long prestataireId) {
        return factureIndividuelRepository.findTotalPatientByPrestataire(prestataireId);
    }

    @Transactional(readOnly = true)
    public long findTotalPatientByPrestataireAndFiltre(Long prestataireId, LocalDate dateDebutMois,
            LocalDate dateFinMois, Long assureurId, Long typeBeneficiaireId) {
        return factureIndividuelRepository.findTotalPatientByPrestataireAndFiltre(prestataireId, dateDebutMois,
                dateFinMois, assureurId, typeBeneficiaireId);
    }

    @Transactional(readOnly = true)
    public List<Long> findListPatientByPrestataireAndFiltre(Long prestataireId, LocalDate dateDebutMois,
            LocalDate dateFinMois, Long assureurId, Long typeBeneficiaireId) {
        return factureIndividuelRepository.findListPatientByPrestataireAndFiltre(prestataireId, dateDebutMois,
                dateFinMois, assureurId, typeBeneficiaireId);
    }

    @Transactional(readOnly = true)
    public long findTotalPatientByDayByPrestataire(Long prestataireId, Instant currentDate) {
        return factureIndividuelRepository.findTotalPatientByDayByPrestataire(prestataireId, currentDate);
    }

    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findLastFactureIndivByPrestataire(Long prestataireId, Pageable pageable) {
        return factureIndividuelRepository.findLastFactureIndivByPrestataire(prestataireId, pageable)
                .map(factureIndividuelMapper::toDto);
    }

    @Transactional(readOnly = true)
    public List<FactureIndividuelDTO> findAllFacturesByPrestataire(Long prestataireId) {
        return factureIndividuelRepository.findAllFacturesByPrestataire(prestataireId).stream()
                .map(factureIndividuelMapper::toDto).collect(Collectors.toCollection(LinkedList::new));
    }

    @Transactional(readOnly = true)
    public List<InfosFactureIndividuelleFiltreDto> findAllFacturesByPrestataireFiltre(Long prestataireId,
            LocalDate dateDebutMois, LocalDate dateFinMois, Long assureurId, Long typeBeneficiaireId) {
        return factureIndividuelRepository.findAllFacturesByPrestataireFiltre(prestataireId, dateDebutMois, dateFinMois,
                assureurId, typeBeneficiaireId);
    }

    @Transactional(readOnly = true)
    public Long findNbreJour(Long prestataireId, LocalDate dateDebutMois, LocalDate dateFinMois, Long assureurId,
            Long typeBeneficiaireId) {
        return factureIndividuelRepository.findNbreJour(prestataireId, dateDebutMois, dateFinMois, assureurId,
                typeBeneficiaireId);
    }

    @Transactional(readOnly = true)
    public Long countAllFacturesByPrestataire(Long prestataireId) {
        return factureIndividuelRepository.countAllFacturesByPrestataire(prestataireId);
    }

    @Transactional(readOnly = true)
    public Long countFIGratuit(int anneeEncours) {
        log.debug("REST anneeEncours service:{}", anneeEncours);
        return factureIndividuelRepository.countFIGratuit(anneeEncours);
    }

    @Transactional(readOnly = true)
    public Long countpatientFIGratuit(int anneeEncours) {
        return factureIndividuelRepository.countpatientFIGratuit(anneeEncours);
    }

    @Transactional(readOnly = true)
    public Long countpatientFIGratuitByRegion(Long regionId, int anneeEncours) {
        return factureIndividuelRepository.countpatientFIGratuitByRegion(regionId, anneeEncours);
    }

    @Transactional(readOnly = true)
    public Long countAllFacturesIndiv(int anneeEncours) {
        return factureIndividuelRepository.countAllFacturesIndiv(anneeEncours);
    }

    @Transactional(readOnly = true)
    public Long countAllFacturesIndivByRegion(Long regionId) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        LocalDate date = LocalDate.now();

        // now.getYear();

        return factureIndividuelRepository.countAllFacturesIndivByRegion(regionId, date.getYear());
    }

    @Transactional(readOnly = true)
    public Double sumMontantTotalFI(int anneeEncours) {
        return factureIndividuelRepository.sumMontantTotalFI(anneeEncours);
    }

    @Transactional(readOnly = true)
    public Double sumMontantFIGratuit(int anneeEncours) {
        return factureIndividuelRepository.sumMontantFIGratuit(anneeEncours);
    }

    public List<PalmaresBenefDto> findPlusGrandConsomateur(Long assureurId, Instant dateDebut, Instant dateFin) {
        return factureIndividuelRepository.findPlusGrandConsomateur(assureurId, dateDebut, dateFin);
    }

    @Transactional(readOnly = true)
    public Double sumMontantTotalFIByRegion(Long regionId, int anneeEncours) {
        return factureIndividuelRepository.sumMontantTotalFIByRegion(regionId, anneeEncours);
    }

    ///////////////////////////////// pour
    ///////////////////////////////// udam////////////////////////////////////////////////////////////////////////////////////////////////////

    public List<PalmaresBenefUdamDto> findPlusGrandConsomateurUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin) {
        return factureIndividuelRepository.findPlusGrandConsomateurUdam(assureurId, dateDebut, dateFin);
    }

    public List<PalmaresBenefUdamDto> findPlusGrandConsomateurPrestationUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin) {
        log.debug("assureurId1 = {}, InstantdateDebut1 = {}, InstantdateFin1 = {}", assureurId, dateDebut, dateFin);
        log.debug("reponse requete = {},",
                factureIndividuelRepository.findPlusGrandConsomateurPrestationUdam(assureurId, dateDebut, dateFin));
        return factureIndividuelRepository.findPlusGrandConsomateurPrestationUdam(assureurId, dateDebut, dateFin);
    }

    public List<PalmaresPrestataireDto> findPalmaresPrestataireUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin,
            String natureFacture) {
        return factureIndividuelRepository.findPalmaresPrestataireUdam(assureurId, dateDebut, dateFin, natureFacture);
    }

    public List<PalmaresPrestataireDto> findPalmaresPrestatairePrestationUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin) {
        return factureIndividuelRepository.findPalmaresPrestatairePrestationUdam(assureurId, dateDebut, dateFin);
    }

    public List<PalmaresPrestataireDto> findPalmaredPrestataireActesUdam(Long assureurId, LocalDate dateDebut,
            LocalDate dateFin) {
        return factureIndividuelRepository.findPalmaredPrestataireActesUdam(assureurId, dateDebut, dateFin);
    }

    public Long findNombreActeByTypeBenef(Long typeBeneficiaireId, Long assureurId, LocalDate dateDebut,
            LocalDate dateFin) {
        return factureIndividuelRepository.findNombreActeByTypeBenef(typeBeneficiaireId, assureurId, dateDebut,
                dateFin);
    }

    //////////////////////////////////////////////////////////// fin udam
    //////////////////////////////////////////////////////////// /////////////////////////////////////////////////////////////

    public List<PalmaresBenefDto> findPlusGrandConsomateurPrestation(Long assureurId, Instant dateDebut,
            Instant dateFin) {
        return factureIndividuelRepository.findPlusGrandConsomateurPrestation(assureurId, dateDebut, dateFin);
    }

    public List<PalmaresPrestataireDto> findPalmaresPrestataire(Long assureurId, Instant dateDebut, Instant dateFin,
            String natureFacture) {
        return factureIndividuelRepository.findPalmaresPrestataire(assureurId, dateDebut, dateFin, natureFacture);
    }

    public List<PalmaresPrestataireDto> findPalmaresPrestatairePrestation(Long assureurId, Instant dateDebut,
            Instant dateFin) {
        return factureIndividuelRepository.findPalmaresPrestatairePrestation(assureurId, dateDebut, dateFin);
    }

    public List<PalmaresPrestaPharmaDto> findPalmaresPrestatairePharmacie(Long assureurId, Instant dateDebut,
            Instant dateFin) {
        return factureIndividuelRepository.findPalmaresPrestatairePharmacie(assureurId, dateDebut, dateFin);
    }

    public List<PalmaresPrestataireDto> findPalmaredPrestataireActes(Long assureurId, Instant dateDebut,
            Instant dateFin) {
        return factureIndividuelRepository.findPalmaredPrestataireActes(assureurId, dateDebut, dateFin);
    }

    public List<PalmaresPrestaPharmaDto> findPalmaresPrestataireOrdonnanceMedic(Long assureurId, Instant dateDebut,
            Instant dateFin) {
        return factureIndividuelRepository.findPalmaresPrestataireOrdonnanceMedic(assureurId, dateDebut, dateFin);
    }

    public Long findTotalFactureIndivAssureur(Long assureurId) {
        return factureIndividuelRepository.findTotalFactureIndivAssureur(assureurId);
    }

    public double findMontantTotalFacturesAssureur(Long assureurId) {
        return factureIndividuelRepository.findMontantTotalFacturesAssureur(assureurId);

    }

    // ------------------------- Méthodes pour la facturation de l'UDAM
    // -----------------

    /**
     * Get all the factureIndividuels By Structure and motCles.
     *
     * @param structureId,motCles,dateDebut,dateFin
     * @return MntTotal
     */
    public MontantsTotauxFactureIndivUdamDTO getMontantByStructureAndMotcles(Long structureId, Instant dateDebut,
            Instant dateFin, List<Long> idsPersonnePhysique,
            String telAccompagnant, String typePiece,
            String piece, Long assureur,
            String natureFacture, String etat, String serviceTraitant) {
        log.debug("Request to get MntTotal of factureIndividuels By structure and mot-cles : {},{}", structureId,
                idsPersonnePhysique);
        return factureIndividuelRepository.getMontantByStructureAndMotcles(structureId, dateDebut, dateFin,
                idsPersonnePhysique, telAccompagnant, typePiece, piece, assureur, natureFacture, etat, serviceTraitant);
    }

    /**
     * Get all the factureIndividuels By Structure and motCles.
     *
     * @param structureId,motCles,dateDebut,dateFin,pageable
     * @return the list of entities
     */
    @Transactional(readOnly = true)
    public Page<FactureIndividuelDTO> findByStructureEtMotcles(Long structureId, Instant dateDebut, Instant dateFin,
            List<Long> idsPersonnePhysique, String telAccompagnant, String typePiece, String piece, Long assureur,
            String natureFacture, String etat, String serviceTraitant, Pageable pageable) {
        log.debug("Request to get All of factureIndividuels By structure and mot-cles");
        return factureIndividuelRepository
                .findByStructureEtMotcles(structureId, dateDebut, dateFin, idsPersonnePhysique, telAccompagnant,
                        typePiece, piece, assureur, natureFacture, etat, serviceTraitant, pageable)
                .map(factureIndividuelMapper::toDto);
    }

}
