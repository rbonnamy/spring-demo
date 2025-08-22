package fr.diginamic.sdemo.compteurs;

/**
 * Classe qui sert à générer un identifiant pour les villes
 */
public class VilleId {

    /** compteur qui permet de générer l'id d'une ville */
    public static int compteur=1;

    /**
     * Méthode qui retourne la valeur suivante de l'identifiant
     * @return int
     */
    public static int next(){
        return compteur++;
    }
}
