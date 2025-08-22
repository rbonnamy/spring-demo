package fr.diginamic.sdemo.dtos;

import fr.diginamic.sdemo.entites.Departement;
import fr.diginamic.sdemo.entites.Ville;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DepartementDto {

    private int id;

    private String nom;

    @Size(min=2, max=3, message="{departement.code.size}")
    private String code;

    public DepartementDto(){

    }

    public DepartementDto(Departement entite){
        setId(entite.getId());
        setNom(entite.getNom());
        setCode(entite.getCode());
    }

    /**
     * Getter
     *
     * @return code
     */
    public String getCode() {
        return code;
    }

    /**
     * Setter
     *
     * @param code code
     */
    public void setCode(String code) {
        this.code = code;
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
}
