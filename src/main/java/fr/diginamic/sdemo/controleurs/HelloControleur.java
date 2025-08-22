package fr.diginamic.sdemo.controleurs;

import fr.diginamic.sdemo.services.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur de démonstration
 */
@RestController
@RequestMapping("/hello")
public class HelloControleur {

    /** service qui retourne un message au format String */
    @Autowired
    private HelloService service;

    /**
     * Méthode qui retourne un message de bienvenue
     * @return String
     */
    @GetMapping
    public String direHello(){
        return service.salutations();
    }
} 