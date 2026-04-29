
package fr.epita.assistants.yakamon.presentation.rest;

import fr.epita.assistants.yakamon.converter.ItemConverter;
import fr.epita.assistants.yakamon.converter.YakadexConverter;
import fr.epita.assistants.yakamon.domain.entity.ItemEntity;
import fr.epita.assistants.yakamon.domain.entity.YakadexEntryEntity;
import fr.epita.assistants.yakamon.domain.service.ItemService;
import fr.epita.assistants.yakamon.domain.service.YakadexEntryService;
import fr.epita.assistants.yakamon.presentation.api.response.InventoryResponse;
import fr.epita.assistants.yakamon.presentation.api.response.YakadexEntryResponse;
import fr.epita.assistants.yakamon.presentation.api.response.YakadexResponse;
import fr.epita.assistants.yakamon.utils.Item;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.stream.Collectors;

@Path("/")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class InventoryResource {

    @Inject
    ItemService itemService;
    @Inject ItemConverter itemConverter;
    @Path("/inventory")
    @GET
    public Response getInventory() {

        List<ItemEntity> entities = itemService.getInventory();

        List<Item> itemDTOs = entities.stream()
                .map(itemConverter::toResponse)
                .collect(Collectors.toList());

        return Response.ok(new InventoryResponse(itemDTOs)).build();
    }


    @Inject
    YakadexEntryService yakadexService;
    @Inject
    YakadexConverter yakadexConverter;


    @Path("/yakadex")
    @GET
    public Response getAll(@QueryParam("only_missing") @DefaultValue("false") boolean miss) {
        List<YakadexEntryEntity> entity = yakadexService.getAll(miss);

        YakadexResponse res = yakadexConverter.torep(entity);

        return Response.ok(res).build();
    }

    @GET
    @Path("yakadex/{id}")
    public Response getById(@PathParam("id") int id) {
        YakadexEntryEntity entity = yakadexService.getById(id);
        return Response.ok(yakadexConverter.toResponse(entity)).build();
    }
}

