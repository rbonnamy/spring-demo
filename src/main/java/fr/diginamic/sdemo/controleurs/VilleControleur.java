package fr.diginamic.sdemo.controleurs;

import fr.diginamic.sdemo.dtos.VilleDto;
import fr.diginamic.sdemo.entites.Ville;
import fr.diginamic.sdemo.exceptions.ExceptionFonctionnelle;
import fr.diginamic.sdemo.services.VilleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


/**
 * Contrôleur qui prend en charge la gestion des villes
 */
@RestController
@RequestMapping("/villes")
public class VilleControleur {

    /** Classe de service pour la gestion des CU sur les villes */
    @Autowired
    private VilleService villeService;
    /**
     * Retourne la liste de toutes les villes
     * @return Liste de {@link Ville}
     */
    @GetMapping
    public List<VilleDto> getVilles(){
        return villeService.extraire();
    }

    /**
     * Retourne une ville à partir d'un identifiant passé en paramètre
     * @param id identifiant de la ville recherchée
     * @return {@link Ville}
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getVille(@PathVariable int id) throws ExceptionFonctionnelle {

        return villeService.extraire(id);
    }

    /**
     * Insère une nouvelle ville. Attention le nom doit être unique.
     * La méthode génère un identifiant pour la nouvelle ville
     * @param nvVilleDto nouvelle ville à insérer
     * @return ResponseEntity : statut HTTP + message
     */
    @PostMapping
    public ResponseEntity<?> insererVille(@RequestBody VilleDto nvVilleDto) throws ExceptionFonctionnelle {

        return villeService.creerVille(nvVilleDto);
    }

    /**
     * Modifie une ville existante. Attention l'identifiant doit être fourni.
     * @param villeDto ville à modifier
     * @return ResponseEntity : statut HTTP + message
     */
    @PutMapping
    public ResponseEntity<?> modifierVille(@RequestBody VilleDto villeDto) throws ExceptionFonctionnelle {

        return villeService.modifierVille(villeDto);
    }

    /**
     * Supprime la ville dont l'identifiant est passé en paramètre
     * @param id identifiant
     * @return ResponseEntity : statut HTTP + message
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerVille(@PathVariable int id) throws ExceptionFonctionnelle {
        return villeService.supprimerVille(id);
    }
}
