package fr.diginamic.sdemo.controleurs;

import fr.diginamic.sdemo.dtos.DepartementDto;
import fr.diginamic.sdemo.entites.Departement;
import fr.diginamic.sdemo.entites.Ville;
import fr.diginamic.sdemo.exceptions.ExceptionFonctionnelle;
import fr.diginamic.sdemo.services.DepartementService;
import fr.diginamic.sdemo.services.VilleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * Contrôleur qui prend en charge la gestion des départements
 */
@RestController
@RequestMapping("/departements")
public class DepartementControleur {

    private final DepartementService service;
    private final VilleService villeService;

    public DepartementControleur(DepartementService service, VilleService villeService) {
        this.service = service;
        this.villeService = villeService;
    }

    /**
     * Retourne la liste de toutes les départements
     * @return Liste de {@link Departement}
     */
    @GetMapping
    public List<DepartementDto> getDepartements(){

        return service.extraire();
    }

    /**
     * Retourne un département à partir d'un identifiant passé en paramètre
     * @param id identifiant du département recherchée
     * @return {@link Ville}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getDepartement(@PathVariable int id) throws ExceptionFonctionnelle {

        return service.extraire(id);
    }

    /**
     * Retourne les N plus grandes villes d'un département donné.
     * @param code code du département
     * @param n nombre de villes à rechercher
     * @return {@link Ville}
     */
    @GetMapping("/{code}/villes/{n}")
    public ResponseEntity<?> getVilles(@PathVariable String code, @PathVariable int n) throws ExceptionFonctionnelle {

        return villeService.extraire(code, n);
    }

    /**
     * Insère un département. Attention le code doit être unique.
     *
     * @param nvDepartementDto nouveau département à insérer
     * @return ResponseEntity : statut HTTP + message
     */
    @PostMapping
    public ResponseEntity<?> inserer(@RequestBody DepartementDto nvDepartementDto) throws ExceptionFonctionnelle {

        return service.creer(nvDepartementDto);
    }

    /**
     * Modifie un département existant. Attention l'identifiant doit être fourni.
     * @param deptDto département à modifier
     * @return ResponseEntity : statut HTTP + message
     */
    @PutMapping
    public ResponseEntity<?> modifier(@RequestBody DepartementDto deptDto) throws ExceptionFonctionnelle {

        return service.modifier(deptDto);
    }

    /**
     * Supprime le département dont l'identifiant est passé en paramètre
     * @param id identifiant
     * @return ResponseEntity : statut HTTP + message
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimer(@PathVariable int id) throws ExceptionFonctionnelle {
        return service.supprimer(id);
    }
}
