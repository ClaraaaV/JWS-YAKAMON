package fr.epita.assistants.yakamon.domain.service;

import fr.epita.assistants.yakamon.converter.PlayerConverter;
import fr.epita.assistants.yakamon.data.model.PlayerModel;
import fr.epita.assistants.yakamon.data.repository.PlayerRepository;
import fr.epita.assistants.yakamon.domain.entity.PlayerEntity;
import fr.epita.assistants.yakamon.utils.Direction;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.time.LocalDateTime;

public class PlayerService{

    @Inject PlayerConverter playerConverter;
    @Inject PlayerRepository playerRepository;
    @Inject GameService gameService;

    public static PlayerEntity startGame(String name){
        PlayerEntity player = new PlayerEntity();
        player.setName(name);
        player.setPosX(0);
        player.setPosY(0);
        player.setLastCatch(null);
        player.setLastFeed(null);
        player.setLastMove(null);
        player.setLastCollect(null);
        return player;
    }

    public PlayerEntity getCurrentPlayer(){
        PlayerModel model = playerRepository.findAll().firstResult();
        if(model == null){
            throw new WebApplicationException(Response.Status.BAD_REQUEST); // EXCEPTION
        }
        return playerConverter.convertToEntity(model);
    }

    /*public PlayerEntity move(Direction direction){
        PlayerModel model = playerRepository.findAll().firstResult();
        if(model == null){
            return null; // EXCEPTION
        }

        /*if(model.getLastMove() != null){
            LocalDateTime now = LocalDateTime.now();
            LocalDateTime last = model.getLastMove();
            Integer res = now - last;
            if(timeLastMove < 1000){
                return null; // EXCEPTION
            }
        }
    }*/
}