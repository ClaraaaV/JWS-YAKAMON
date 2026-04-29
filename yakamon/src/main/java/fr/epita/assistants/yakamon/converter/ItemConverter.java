package fr.epita.assistants.yakamon.converter;

import fr.epita.assistants.yakamon.data.model.ItemModel;
import fr.epita.assistants.yakamon.domain.entity.ItemEntity;
import fr.epita.assistants.yakamon.utils.Item;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

public class ItemConverter{
    public ItemModel convert(ItemEntity entity){
        ItemModel model = new ItemModel();
        model.setQuantity(entity.getQuantity());
        model.setType(entity.getType());
        return model;
    }

    public Item toResponse(ItemEntity entity) {
        return new Item(
                entity.getType(),
                entity.getQuantity()
        );
    }

    public ItemEntity toEntity(ItemModel model) {
        return new ItemEntity(model.getId(),model.getQuantity(),model.getType());
    }
}
