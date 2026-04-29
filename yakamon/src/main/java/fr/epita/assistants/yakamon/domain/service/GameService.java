package fr.epita.assistants.yakamon.domain.service;


import fr.epita.assistants.yakamon.utils.ErrorCode;
import jakarta.inject.Inject;
import fr.epita.assistants.yakamon.converter.GameConverter;
import fr.epita.assistants.yakamon.converter.ItemConverter;
import fr.epita.assistants.yakamon.converter.PlayerConverter;
import fr.epita.assistants.yakamon.data.model.GameModel;
import fr.epita.assistants.yakamon.data.model.ItemModel;
import fr.epita.assistants.yakamon.data.model.PlayerModel;
import fr.epita.assistants.yakamon.data.repository.*;
import fr.epita.assistants.yakamon.domain.entity.GameEntity;
import fr.epita.assistants.yakamon.domain.entity.ItemEntity;
import fr.epita.assistants.yakamon.domain.entity.PlayerEntity;
import fr.epita.assistants.yakamon.utils.tile.Collectible;
import fr.epita.assistants.yakamon.utils.tile.CollectibleUtils;
import fr.epita.assistants.yakamon.utils.tile.TerrainType;
import fr.epita.assistants.yakamon.utils.tile.TileType;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

@Transactional
@ApplicationScoped
public class GameService{

    @Inject PlayerRepository playerRepository;
    @Inject GameRepository gameRepository;
    @Inject ItemRepository itemRepository;
    @Inject YakadexEntryRepository yakadexEntryRepository;
    @Inject YakamonRepository yakamonRepository;

    @Inject GameConverter gameConverter;
    @Inject PlayerConverter playerConverter;
    @Inject ItemConverter itemConverter;
    @Inject YakadexEntryService yakadexEntryService;

    //@Inject
    public GameEntity startG(String mapPath, String name){
        if(name == null || null == mapPath || name == "" ){
            ErrorCode.EXAMPLE_ERROR.throwException();
            return null;
        }

        playerRepository.deleteAll();
        gameRepository.deleteAll();
        itemRepository.deleteAll();
        //yakadexEntryRepository.deleteAll();
        //yakamonRepository.deleteAll();

        yakadexEntryService.startGame();



        PlayerEntity player  = PlayerService.startGame(name);
        ItemEntity item = ItemService.startItem();
        item.setType(fr.epita.assistants.yakamon.utils.tile.ItemType.YAKABALL);
        GameEntity game = GameService.parse(mapPath);



        PlayerModel playerModel = playerConverter.convert(player);
        ItemModel itemModel = itemConverter.convert(item);
        GameModel gameModel = gameConverter.convert(game);

        playerRepository.persist(playerModel);
        itemRepository.persist(itemModel);
        gameRepository.persist(gameModel); //save

        return game;
    }


    public static GameEntity parse(String mapPath){
        Path path = Path.of(mapPath);
        //if (!Files.exists(path)) {
        //    throw new WebApplicationException(Response.Status.BAD_REQUEST);
        //}
        ArrayList<String> lines;

        try {
            lines = (ArrayList<String>) Files.readAllLines(path);
        } catch (IOException e) {
            ErrorCode.EXAMPLE_ERROR.throwException();
            return null;
            //return Response.status(400).build();
        }

        ArrayList<ArrayList<TileType>> grid = new ArrayList<>();

        for (String line : lines) {
            ArrayList<TileType> row = new ArrayList<>();

            for (int i = 0; i < line.length(); i += 3) {
                if (i + 2 >= line.length()){
                    break;
                }

                int count = line.charAt(i) - 48;

                char terrainChar = line.charAt(i + 1);
                TerrainType terrain = TerrainType.getTerrain(terrainChar);

                char collectibleChar = line.charAt(i + 2);
                Collectible collectible = CollectibleUtils.getCollectible(collectibleChar);

                for (int k = 0; k < count; k++) {
                    row.add(new TileType(terrain, collectible));
                }
            }
            grid.add(row);
        }

        GameEntity res = new GameEntity();
        res.setMap(grid);
        res.setMapString(String.join(";", lines));

        System.out.println(res.getMapString());

        return res;
    }

}