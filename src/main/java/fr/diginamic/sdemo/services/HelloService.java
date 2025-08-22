package fr.diginamic.sdemo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Classe de service de démo.
 */
@Service
public class HelloService {

    /**
     * Retourne un message de bienvenue
     * @return String
     */
    public String salutations(){
        return "Bonjour tout le monde !";
    }

}
