package fr.epita.assistants.yakamon.domain.entity;

import fr.epita.assistants.yakamon.utils.tile.TileType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Array;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GameEntity {
    public Integer id;
    public ArrayList<ArrayList<TileType>> map;
    public String mapString;
}