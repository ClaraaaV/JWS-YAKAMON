package fr.epita.assistants.yakamon.data.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity @Table(name = "yakamon")
@Getter
@Setter
public class YakamonModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(name = "energy_points") private Integer energyPoints;
    @ManyToOne @JoinColumn(name = "yakadex_entry_id") private YakadexEntryModel yakadexEntry;
    @Column(name = "nickname") private String nickname;
}