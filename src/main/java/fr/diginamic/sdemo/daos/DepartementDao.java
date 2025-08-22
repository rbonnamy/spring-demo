package fr.diginamic.sdemo.daos;

import fr.diginamic.sdemo.entites.Departement;
import fr.diginamic.sdemo.entites.Ville;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * DAO qui gère la persistance des départements
 */
@Repository
public class DepartementDao {

    /** entity manager */
    @PersistenceContext
    private EntityManager em;

    /**
     * Retourne la liste de tous les départements
     * @return List de Departement
     */
    public List<Departement> findAll(){
        TypedQuery<Departement> query = em.createQuery("FROM Departement", Departement.class);
        return query.getResultList();
    }

    /**
     * Extrait un département à partir d'un identifiant
     * @param id identifiant
     * @return Departement
     */
    public Departement findById(int id){

        return em.find(Departement.class, id);
    }

    /**
     * Extrait un département à partir de son code
     * @param code code
     * @return Departement
     */
    public Departement findByCode(String code) {
        TypedQuery<Departement> query = em.createQuery("FROM Departement WHERE code=:code", Departement.class);
        query.setParameter("code", code);
        return query.getResultStream().findAny().orElse(null);
    }

    /**
     * Insère un département en base de données
     * @param entity département à insérer
     */
    public void inserer(Departement entity) {
        em.persist(entity);
    }

    /**
     * Modifie un département issu de la base de données avec des données provenant de la vue
     * @param deptDB département à modifier
     * @param departement données provenant de la vue
     */
    public void modifier(Departement deptDB, Departement departement) {
        deptDB.setNom(departement.getNom());
        deptDB.setCode(departement.getCode());
    }


    /**
     * Supprime un département
     * @param entity département à supprimer
     */
    public void supprimer(Departement entity) {
        em.remove(entity);
    }

}
