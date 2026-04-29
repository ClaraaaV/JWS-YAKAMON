package fr.epita.assistants.yakamon.converter;

import fr.epita.assistants.yakamon.data.model.YakadexEntryModel;
import fr.epita.assistants.yakamon.domain.entity.YakadexEntryEntity;
import fr.epita.assistants.yakamon.presentation.api.response.YakadexEntryResponse;
import fr.epita.assistants.yakamon.presentation.api.response.YakadexResponse;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class YakadexConverter {

    public YakadexEntryEntity toEntity(YakadexEntryModel model) {
        YakadexEntryEntity entity = new YakadexEntryEntity();
        entity.setId(model.getId());
        entity.setName(model.getName());
        entity.setDescription(model.getDescription());
        entity.setCaught(model.getCaught());
        entity.setFirstType(model.getFirstType());
        entity.setSecondType(model.getSecondType());
        entity.setEvolveThreshold(model.getEvolveThreshold());

        if (model.getEvolution() != null) {
            YakadexEntryEntity evoEntity = new YakadexEntryEntity();
            evoEntity.setId(model.getEvolution().getId());
            entity.setEvolution(evoEntity.getId());
        }
        return entity;
    }

    public YakadexEntryResponse toResponse(YakadexEntryEntity entity) {
        YakadexEntryResponse res = new YakadexEntryResponse();

        res.setId(entity.getId());
        res.setName(entity.getName());
        res.setCaught(entity.getCaught());

        if (entity.getCaught()==Boolean.TRUE) {
            res.setFirstType(entity.getFirstType());
            res.setSecondType(entity.getSecondType());
            res.setDescription(entity.getDescription());
            res.setEvolveThreshold(entity.getEvolveThreshold());

            if (entity.getEvolution() != null) {
                res.setEvolutionId(entity.getEvolution());
            }
        }

        return res;
    }

    public YakadexResponse torep(List<YakadexEntryEntity> list) {
        List<YakadexEntryResponse> r = new ArrayList<>();
        for(YakadexEntryEntity e: list ){
            r.add(toResponse(e));
        }
        YakadexResponse res = new YakadexResponse();

        res.setEntries(r);
        return res;
    }
}
