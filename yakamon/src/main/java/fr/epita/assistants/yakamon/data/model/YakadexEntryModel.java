package fr.epita.assistants.yakamon.data.model;


import fr.epita.assistants.yakamon.utils.ElementType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity @Table(name = "yakadex_entry")
@Getter @Setter
public class YakadexEntryModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @OneToOne
    @JoinColumn(name = "evolution_id")
    public YakadexEntryModel evolution;
    @Column(name = "evolve_threshold") private Integer evolveThreshold;


    @Column(name = "description") private String description;

    @Enumerated(EnumType.STRING) @Column(name = "first_type") private ElementType firstType;
    @Enumerated(EnumType.STRING) @Column(name = "second_type") private ElementType secondType;
    @Column(name = "caught") private Boolean caught;
    private String name;
}