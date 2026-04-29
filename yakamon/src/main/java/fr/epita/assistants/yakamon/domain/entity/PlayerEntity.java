package fr.epita.assistants.yakamon.domain.entity;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayerEntity {
    private UUID uuid;

    private LocalDateTime lastFeed;

    private LocalDateTime lastCollect;

    private LocalDateTime lastCatch;

    private LocalDateTime lastMove;

    private Integer posX;

    private Integer posY;
    private String name;
}