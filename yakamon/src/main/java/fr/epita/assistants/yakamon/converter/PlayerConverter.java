package fr.epita.assistants.yakamon.converter;

import fr.epita.assistants.yakamon.data.model.PlayerModel;
import fr.epita.assistants.yakamon.domain.entity.PlayerEntity;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

public class PlayerConverter{
    public PlayerModel convert(PlayerEntity entity){
        PlayerModel model = new PlayerModel();
        model.setName(entity.getName());
        model.setPosX(entity.getPosX());
        model.setPosY(entity.getPosY());
        model.setLastCatch(entity.getLastCatch());
        model.setLastCollect(entity.getLastCollect());
        model.setLastFeed(entity.getLastFeed());
        model.setLastMove(entity.getLastMove());
        return model;
    }

    public PlayerEntity convertToEntity(PlayerModel model){
        PlayerEntity entity = new PlayerEntity();
        entity.setName(model.getName());
        entity.setPosX(model.getPosX());
        entity.setPosY(model.getPosY());
        entity.setLastCatch(model.getLastCatch());
        entity.setLastCollect(model.getLastCollect());
        entity.setLastFeed(model.getLastFeed());
        entity.setLastMove(model.getLastMove());
        return entity;
    }

}