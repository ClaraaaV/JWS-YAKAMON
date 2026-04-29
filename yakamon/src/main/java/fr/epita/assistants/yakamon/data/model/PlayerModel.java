package fr.epita.assistants.yakamon.data.model;

import fr.epita.assistants.yakamon.utils.Item;
import fr.epita.assistants.yakamon.utils.tile.ItemType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.security.Timestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity @Table(name = "player")
@Getter
@Setter
public class PlayerModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID uuid;

    @Column(name = "last_feed")
    private LocalDateTime lastFeed;
    @Column(name = "last_collect")
    private LocalDateTime lastCollect;
    @Column(name = "last_catch")
    private LocalDateTime lastCatch;
    @Column(name = "last_move")
    private LocalDateTime lastMove;
    @Column(name = "pos_x")
    private Integer posX;
    @Column(name = "pos_y")
    private Integer posY;
    private String name;

}