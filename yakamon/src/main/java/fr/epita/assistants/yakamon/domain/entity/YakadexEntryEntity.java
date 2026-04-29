package fr.epita.assistants.yakamon.domain.entity;


import fr.epita.assistants.yakamon.utils.ElementType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class YakadexEntryEntity {
    private Integer id;

    public Integer evolution;
    private Integer evolveThreshold;


    private String description;

    private ElementType firstType;
    private ElementType secondType;
    private Boolean caught;
    private String name;
}