package fr.epita.assistants.yakamon.data.model;

import io.vertx.core.spi.tracing.TagExtractor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Array;
import org.hibernate.annotations.ColumnDefault;
import org.w3c.dom.Text;

import java.util.ArrayList;

@Entity @Table(name = "game")
@Getter
@Setter
public class GameModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "TEXT") private String map;

}