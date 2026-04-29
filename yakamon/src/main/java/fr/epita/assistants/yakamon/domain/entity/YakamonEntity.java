package fr.epita.assistants.yakamon.domain.entity;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class YakamonEntity {
    private UUID uuid;

    private Integer energyPoints;
    private Integer yakadexEntryId;
    private String nickname;
}