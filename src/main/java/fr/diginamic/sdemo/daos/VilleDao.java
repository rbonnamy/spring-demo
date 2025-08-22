package fr.diginamic.sdemo.daos;

import fr.diginamic.sdemo.entites.Ville;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * DAO qui gère la persistance des villes
 */
@Repository
public class VilleDao {

    /** entity manager */
    @PersistenceContext
    private EntityManager em;

    /**
     * Retourne la liste de toutes les villes
     * @return List de Ville
     */
    public List<Ville> findAll(){
        TypedQuery<Ville> query = em.createQuery("FROM Ville", Ville.class);
        return query.getResultList();
    }

    /**
     * Recherche toutes les villes d'un département donné
     * @param codeDepartement code département
     * @param n nombre de lignes max
     * @return List de Ville
     */
    public List<Ville> findTopNByDepartementCode(String codeDepartement, int n) {
        TypedQuery<Ville> query = em.createQuery("FROM Ville v WHERE v.departement.code=:code ORDER BY v.nbHabitants DESC", Ville.class)
                                    .setMaxResults(n);
        query.setParameter("code", codeDepartement);
        return query.getResultList();
    }

    /**
     * Extrait une ville à partir d'un identifiant
     * @param id identifiant
     * @return Ville
     */
    public Ville findById(int id){

        return em.find(Ville.class, id);
    }

    /**
     * Insère une ville en base de données
     * @param ville ville à insérer
     */
    public void inserer(Ville ville) {
        em.persist(ville);
    }

    /**
     * Modifie une ville issue de la base de données avec des données provenant de la vue
     * @param villeDB ville à modifier
     * @param ville données provenant de la vue
     */
    public void modifier(Ville villeDB, Ville ville) {
        villeDB.setNom(ville.getNom());
        villeDB.setNbHabitants(ville.getNbHabitants());
        villeDB.setDepartement(ville.getDepartement());
    }

    /**
     * Supprime une ville
     * @param selected ville à supprimer
     */
    public void supprimer(Ville selected) {
        em.remove(selected);
    }

}
