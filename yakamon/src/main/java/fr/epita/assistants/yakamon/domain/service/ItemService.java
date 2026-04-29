package fr.epita.assistants.yakamon.domain.service;

import fr.epita.assistants.yakamon.converter.ItemConverter;
import fr.epita.assistants.yakamon.data.repository.ItemRepository;
import fr.epita.assistants.yakamon.data.repository.PlayerRepository;
import fr.epita.assistants.yakamon.domain.entity.ItemEntity;
import fr.epita.assistants.yakamon.utils.ErrorCode;
import fr.epita.assistants.yakamon.utils.Item;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Transactional
@ApplicationScoped
public class ItemService {
    @Inject
    PlayerRepository playerRepository;
    @Inject
    ItemRepository itemRepository;
    @Inject
    ItemConverter itemConverter;
    public static ItemEntity startItem() {
        ItemEntity item = new ItemEntity();
        item.setQuantity(5);
        return item;
    }


    public List<ItemEntity> getInventory() {
        if (playerRepository.count() == 0) {
            ErrorCode.EXAMPLE_ERROR.throwException();
        }


        return itemRepository.listAll().stream()
                    .map(itemConverter::toEntity)
                    .collect(Collectors.toList());
    }

}



