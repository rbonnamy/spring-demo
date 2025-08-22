package fr.diginamic.sdemo.dtos;

import fr.diginamic.sdemo.entites.Ville;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe abstraite qui propose des méthodes de transformation entre entités et dtos.
 * @param <T> Entité
 * @param <U> Dto
 */
public abstract class AbstractMapper<T, U> {

    /**
     * Transforme une instance de dto en entité
     * @param dto dto à transformer
     * @return T
     */
    public abstract T toEntity(U dto);

    /**
     * Transforme une instance d'entité en dto
     * @param entity entité
     * @return U
     */
    public abstract U toDto(T entity);

    /**
     * Retourne une liste d'entités construite à partir d'une liste de dtos
     * @param dtos dtos
     * @return List de T
     */
    public final List<T> toEntities(List<U> dtos){
        ArrayList<T> entities = new ArrayList<>();
        for (U dto: dtos){
            entities.add(toEntity(dto));
        }
        return entities;
    }

    /**
     * Retourne une liste de dtos construite à partir d'une liste d'entités
     * @param entities entités
     * @return List de U
     */
    public final List<U> toDtos(List<T> entities){
        ArrayList<U> dtos = new ArrayList<>();
        for (T entity: entities){
            dtos.add(toDto(entity));
        }
        return dtos;
    }
}
