package fr.diginamic.sdemo.services;

import fr.diginamic.sdemo.daos.DepartementDao;
import fr.diginamic.sdemo.daos.VilleDao;
import fr.diginamic.sdemo.dtos.VilleDto;
import fr.diginamic.sdemo.dtos.VilleMapper;
import fr.diginamic.sdemo.entites.Departement;
import fr.diginamic.sdemo.entites.Ville;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe traitant tous les cas d'utilisation concernant les villes.
 */
@Service
public class VilleService {

    @Autowired
    private Validator validator;

    @Autowired
    private VilleDao villeDao;

    @Autowired
    private DepartementDao departementDao;

    @Autowired
    private MessageSource messageSource;

    @Autowired
    private VilleMapper mapper;

    /**
     * Extrait la liste de toutes les villes stockées en base
     * @return List de {@link VilleDto}
     */
    public List<VilleDto> extraire(){

        return mapper.toDtos(villeDao.findAll());
    }

    /**
     * Extrait une ville à partir de son identifiant.
     * La ville est retournée dans une réponse avec le statut 200. Dans le cas où la ville
     * n'existe pas, la réponse contient un message d'erreur.
     * @param id identifiant
     * @return ResponseEntity
     */
    public ResponseEntity<?> extraire(int id) {

        Ville selected = villeDao.findById(id);
        if (selected==null){
            String message =  messageSource.getMessage("ville.inexistante", new Object[]{id}, LocaleContextHolder.getLocale());
            return ResponseEntity.badRequest().body(message);
        }
        return ResponseEntity.ok(mapper.toDto(selected));
    }

    /**
     * Extrait la liste des N plus grandes villes d'un département
     * @param codeDepartement code du département
     * @param n valeur du Top N
     * @return List de Ville
     */
    public ResponseEntity<?> extraire(String codeDepartement, int n) {
        List<Ville> villes = villeDao.findTopNByDepartementCode(codeDepartement, n);
        return ResponseEntity.ok(mapper.toDtos(villes));
    }

    /**
     * Crée une ville à partir des données provenant de la vue.
     * Si la ville est créée avec succès, un message de retour avec le statut 200 est retourné.
     * S'il manque des données obligatoires, un message d'erreur avec le statut 400 est retourné.
     * @param villeDto données provenant de la vue
     * @return ResponseEntity
     */
    @Transactional
    public ResponseEntity<?> creerVille(VilleDto villeDto) {

        // contrôles des données entrantes : API bean validation
        Errors result = validator.validateObject(villeDto);
        if (result.hasErrors()){
            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
        }

        // Création de mon entité ville
        Ville ville = mapper.toEntity(villeDto);

        Departement departementDB = departementDao.findByCode(villeDto.getCodeDepartement());
        if (departementDB==null){
            return ResponseEntity.badRequest().body("Le code département n'existe pas.");
        }
        ville.setDepartement(departementDB);

        // Utilisez une DAO pour insérer en base
        villeDao.inserer(ville);
        return ResponseEntity.ok(mapper.toDtos(villeDao.findAll()));
    }

    /**
     * Modifie une ville à partir des données provenant de la vue.
     * Si la ville est modifiée avec succès, un message de retour avec le statut 200 est retourné.
     * S'il manque des données obligatoires, un message d'erreur avec le statut 400 est retourné.
     * @param villeDto données provenant de la vue
     * @return ResponseEntity
     */
    @Transactional
    public ResponseEntity<?> modifierVille(VilleDto villeDto) {

        // contrôles métier : API bean validation
        Errors result = validator.validateObject(villeDto);
        if (result.hasErrors()){
            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
        }

        Ville ville = mapper.toEntity(villeDto);
        Departement departement = departementDao.findByCode(villeDto.getCodeDepartement());
        if (departement==null){
            String message =  messageSource.getMessage("departement.code.inexistant", new Object[]{villeDto.getCodeDepartement()}, LocaleContextHolder.getLocale());
            return ResponseEntity.badRequest().body(message);
        }
        ville.setDepartement(departement);

        Ville villeFromBase = villeDao.findById(ville.getId());
        if (villeFromBase==null){
            String message =  messageSource.getMessage("ville.inexistante", new Object[]{ville.getId()}, LocaleContextHolder.getLocale());
            return ResponseEntity.badRequest().body(message);
        }

        // Utilisez une DAO pour insérer en base
        villeDao.modifier(villeFromBase, ville);
        return ResponseEntity.ok(mapper.toDtos(villeDao.findAll()));
    }

    /**
     * Supprime une ville à partir de son identifiant.
     * Si la ville est supprimée avec succès une réponse avec le statut 200 est retournée.
     * Dans le cas où la ville n'existe pas, la réponse contient un message d'erreur.
     * @param id identifiant
     * @return ResponseEntity
     */
   @Transactional
    public ResponseEntity<?> supprimerVille(int id)  {

        Ville selected = villeDao.findById(id);
        if (selected==null){
            String message =  messageSource.getMessage("ville.inexistante", new Object[]{id}, LocaleContextHolder.getLocale());
            return ResponseEntity.badRequest().body(message);
        }

        // Utilisez une DAO pour insérer en base
        villeDao.supprimer(selected);
        return ResponseEntity.ok(mapper.toDtos(villeDao.findAll()));
    }

}
