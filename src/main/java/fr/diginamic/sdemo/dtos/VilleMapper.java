package fr.diginamic.sdemo.dtos;

import fr.diginamic.sdemo.entites.Ville;
import org.springframework.stereotype.Component;

/**
 * Transforme des Ville en VilleDto et inversement
 */
@Component
public class VilleMapper extends AbstractMapper<Ville, VilleDto> {

    @Override
    public Ville toEntity(VilleDto dto){
        Ville ville = new Ville();
        ville.setId(dto.getId());
        ville.setNom(dto.getNom());
        ville.setNbHabitants(dto.getNbHabitants());
        return ville;
    }

    @Override
    public VilleDto toDto(Ville ville){
        return new VilleDto(ville);
    }
}
