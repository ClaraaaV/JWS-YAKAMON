package fr.epita.assistants.yakamon.converter;

import fr.epita.assistants.yakamon.data.model.GameModel;
import fr.epita.assistants.yakamon.domain.entity.GameEntity;


import fr.epita.assistants.yakamon.presentation.api.response.StartResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.Response;


@ApplicationScoped
public class GameConverter {

    public GameModel convert (GameEntity entity){
        GameModel model = new GameModel();
        model.setMap(entity.getMapString());
        return model;
    }

    /*public GameEntity convertToEntity(GameModel model){
        if (model == null){
            return null;
        }
        GameEntity entity = new GameEntity();
        entity.setId(model.getId());
        entity.setMapString(model.getMap());
        entity.setMap(GameService.parse(model.getMap()).getMap());
        return entity;
    }*/

    public StartResponse convertToResponse(GameEntity game){
        return new StartResponse(game.map);
    }

}