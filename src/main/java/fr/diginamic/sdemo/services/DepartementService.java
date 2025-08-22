package fr.diginamic.sdemo.services;

import fr.diginamic.sdemo.daos.DepartementDao;
import fr.diginamic.sdemo.daos.VilleDao;
import fr.diginamic.sdemo.dtos.DepartementDto;
import fr.diginamic.sdemo.dtos.DepartementMapper;
import fr.diginamic.sdemo.entites.Departement;
import fr.diginamic.sdemo.entites.Ville;
import fr.diginamic.sdemo.exceptions.ExceptionFonctionnelle;
import fr.diginamic.sdemo.utils.MessageHelper;
import jakarta.transaction.Transactional;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.util.List;

/**
 * Classe qui exécute les différents cas d'utilisation associés aux départements
 */
@Service
public class DepartementService {

    private final Validator validator;
    private final DepartementDao dao;
    private final MessageHelper messages;
    private final DepartementMapper mapper;

    public DepartementService(DepartementDao dao, DepartementMapper mapper, MessageHelper messages, Validator validator) {
        this.dao = dao;
        this.mapper = mapper;
        this.messages = messages;
        this.validator = validator;
    }

    /**
     * Extrait la liste des départements
     * @return Departement
     */
    public List<DepartementDto> extraire(){

        return mapper.toDtos(dao.findAll());
    }

    /**
     * Extrait un département à partir de son id et le retourne dans une réponse.
     * Si le département n'existe pas, une réponse avec un statut 400 et un message d'erreur est retournée.
     * @return ResponseEntity
     */
    public ResponseEntity<?> extraire(int id) {

        Departement selected = dao.findById(id);
        if (selected==null){
            String message =  messages.getMessage("entite.inexistante", id);
            return ResponseEntity.badRequest().body(message);
        }
        return ResponseEntity.ok(mapper.toDto(selected));
    }


    /**
     * Crée un département.
     * Si les données du département sont incomplètes ou si son code existe déjà,
     * une réponse avec un statut 400 et un message d'erreur est retournée.
     * @return ResponseEntity
     */
    @Transactional
    public ResponseEntity<?> creer(DepartementDto departementDto) {

        // contrôles métier : API bean validation
        Errors result = validator.validateObject(departementDto);
        if (result.hasErrors()){
            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
        }

        Departement departementDB = dao.findByCode(departementDto.getCode());
        if (departementDB!=null){
            String message = messages.getMessage("departement.code.existe");
            return ResponseEntity.badRequest().body(message);
        }

        Departement departement = mapper.toEntity(departementDto);

        // Utilisez une DAO pour insérer en base
        dao.inserer(departement);
        return ResponseEntity.ok(messages.getMessage("departement.creation.ok"));
    }

    /**
     * Modifie un département.
     * Si les données du département sont incomplètes ou si son code existe déjà,
     * une réponse avec un statut 400 et un message d'erreur est retournée.
     * @return ResponseEntity
     */
    @Transactional
    public ResponseEntity<?> modifier(DepartementDto departementDto) {

        // contrôles métier : API bean validation
        Errors result = validator.validateObject(departementDto);
        if (result.hasErrors()){
            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
        }
        Departement departement = mapper.toEntity(departementDto);

        // On retourne une erreur si le département à modifier n'existe pas
        Departement departementDB = dao.findById(departement.getId());
        if (departementDB==null){
            return ResponseEntity.badRequest().body(messages.getMessage("departement.inexistant", departement.getId()));
        }

        // On retourne une erreur si un département avec un id différent possède le même code.
        // En effet on ne veut pas avoir en base, 2 départements différents avec le même code.
        Departement departementByCode = dao.findByCode(departement.getCode());
        if (departementByCode!=null && departementByCode.getId()!=departement.getId()){
            return ResponseEntity.badRequest().body(messages.getMessage("departement.code.existe"));
        }

        dao.modifier(departementDB, departement);
        return ResponseEntity.ok(messages.getMessage("departement.modification.ok"));
    }


    /**
     * Supprime un département.
     * Si le département n'est pas trouvé, une réponse avec un statut 400 et un message d'erreur est retournée.
     * @return ResponseEntity
     */
    @Transactional
    public ResponseEntity<?> supprimer(int id) {

        Departement selected = dao.findById(id);
        if (selected==null){
            return ResponseEntity.badRequest().body(messages.getMessage("departement.inexistant", id));
        }
        if (!selected.getVilles().isEmpty()){
            return ResponseEntity.badRequest().body(messages.getMessage("departement.non.vide"));
        }
        dao.supprimer(selected);
        return ResponseEntity.ok(messages.getMessage("departement.suppression.ok"));
    }
}
