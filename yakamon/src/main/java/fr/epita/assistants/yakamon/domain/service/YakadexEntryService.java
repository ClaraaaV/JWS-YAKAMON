package fr.epita.assistants.yakamon.domain.service;

import fr.epita.assistants.yakamon.converter.YakadexConverter;
import fr.epita.assistants.yakamon.data.model.YakadexEntryModel;
import fr.epita.assistants.yakamon.data.repository.PlayerRepository;
import fr.epita.assistants.yakamon.data.repository.YakadexEntryRepository;
import fr.epita.assistants.yakamon.domain.entity.YakadexEntryEntity;
import fr.epita.assistants.yakamon.utils.ErrorCode;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.stream.Collectors;

@Transactional
@ApplicationScoped
public class YakadexEntryService{
    @Inject YakadexEntryRepository yakadexEntryRepository;
    @Inject
    PlayerRepository playerRepository;
    @Inject
    YakadexConverter yakadexConverter;
    public void startGame(){
        yakadexEntryRepository.update("caught = false");
    }


    public List<YakadexEntryEntity> getAll(boolean miss) {
        if (playerRepository.count() == 0) {
            ErrorCode.EXAMPLE_ERROR.throwException();
        }

        List<YakadexEntryModel> models;
        if (miss) {
            models = yakadexEntryRepository.list("caught", false);
        } else {
            models = yakadexEntryRepository.listAll();
        }


        return models.stream().map(yakadexConverter::toEntity).collect(Collectors.toList());
    }

    public YakadexEntryEntity getById(int id){
        if (playerRepository.count() == 0) {
            ErrorCode.EXAMPLE2_ERROR.throwException();
        }

        YakadexEntryModel model = yakadexEntryRepository.findById((long) id);
        if (model == null) {
            ErrorCode.EXAMPLE_ERROR.throwException();
        }
        return yakadexConverter.toEntity(model) ;
    }
}



