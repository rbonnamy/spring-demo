package fr.diginamic.sdemo.entites;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * Représente une ville avec un identifiant, un nom et un nombre d'habitants
 */
@Entity
public class Ville {

    /** identifiant */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /** nom */
    private String nom;

    /** nombre d'habitants */
    private int nbHabitants;

    @ManyToOne
    @JoinColumn(name="ID_DEPT")
    private Departement departement;

    /**
     * Constructeur par défaut indispensable à JPA
     */
    public Ville(){

    }

    /**
     * Constructeur
     * @param id identifiant
     * @param nom nom
     * @param nbHabitants nombre d'habitants
     */
    public Ville(int id, String nom, int nbHabitants) {
        this.id = id;
        this.nom = nom;
        this.nbHabitants = nbHabitants;
    }

    @Override
    public boolean equals(Object obj){
        if (!(obj instanceof Ville autre)){
            return false;
        }
        return this.id==autre.getId();
    }

    /**
     * Getter
     *
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * Setter
     *
     * @param id id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Getter
     *
     * @return nbHabitants
     */
    public int getNbHabitants() {
        return nbHabitants;
    }

    /**
     * Setter
     *
     * @param nbHabitants nbHabitants
     */
    public void setNbHabitants(int nbHabitants) {
        this.nbHabitants = nbHabitants;
    }

    /**
     * Getter
     *
     * @return nom
     */
    public String getNom() {
        return nom;
    }

    /**
     * Setter
     *
     * @param nom nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Getter
     *
     * @return departement
     */
    public Departement getDepartement() {
        return departement;
    }

    /**
     * Setter
     *
     * @param departement departement
     */
    public void setDepartement(Departement departement) {
        this.departement = departement;
    }
}
