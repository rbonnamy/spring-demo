package fr.diginamic.sdemo.dtos;

import fr.diginamic.sdemo.entites.Departement;
import fr.diginamic.sdemo.entites.Ville;
import org.springframework.stereotype.Component;

/**
 * Transforme des Departement en DepartementDto et inversement
 */
@Component
public class DepartementMapper extends AbstractMapper<Departement, DepartementDto> {

    @Override
    public Departement toEntity(DepartementDto dto){
        Departement ville = new Departement();
        ville.setId(dto.getId());
        ville.setNom(dto.getNom());
        ville.setCode(dto.getCode());
        return ville;
    }

    @Override
    public DepartementDto toDto(Departement bean){
        return new DepartementDto(bean);
    }
}
