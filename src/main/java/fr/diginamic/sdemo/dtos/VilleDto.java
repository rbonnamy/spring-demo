package fr.diginamic.sdemo.dtos;

import fr.diginamic.sdemo.entites.Ville;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class VilleDto {

    private int id;

    @NotNull(message="{ville.nom.notnull}")
    @Size(min=2, message="{ville.nom.min}")
    private String nom;

    @Min(value=1, message="{ville.nbHabitants.min}")
    private int nbHabitants;

    @NotNull(message = "{departement.notnull}")
    private String codeDepartement;

    public VilleDto(){

    }

    public VilleDto(Ville ville){
        setId(ville.getId());
        setNom(ville.getNom());
        setNbHabitants(ville.getNbHabitants());
        if (ville.getDepartement()!=null){
            setCodeDepartement(ville.getDepartement().getCode());
        }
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
     * @return codeDepartement
     */
    public String getCodeDepartement() {
        return codeDepartement;
    }

    /**
     * Setter
     *
     * @param codeDepartement codeDepartement
     */
    public void setCodeDepartement(String codeDepartement) {
        this.codeDepartement = codeDepartement;
    }
}
