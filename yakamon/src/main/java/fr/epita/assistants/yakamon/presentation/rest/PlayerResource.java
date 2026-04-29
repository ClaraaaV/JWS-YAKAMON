package fr.epita.assistants.yakamon.presentation.rest;

import fr.epita.assistants.yakamon.utils.ErrorCode;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class PlayerResource{
    @Path("catch")
    @POST
    public Response catche(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return Response.status(400).build();
    }

    @Path("collect")
    @POST
    public Response collect(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return Response.status(400).build();
    }

    @Path("move")
    @POST
    public Response move(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return Response.status(400).build();
    }

    @Path("player")
    @GET
    public Response player(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return Response.status(400).build();
    }

    @Path("team")
    @GET
    public Response team(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return null;
    }

    @Path("/team/{uuid}/feed")
    @POST
    public Response feed(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return null;
    }

    @Path("/team/{uuid}/evolve")
    @POST
    public Response evolve(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return null;
    }

    @Path("team/{uuid}/release")
    @DELETE
    public Response release(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return null;
    }

    @Path("team/{uuid}/rename")
    @PATCH
    public Response rename(){
        ErrorCode.EXAMPLE_ERROR.throwException();
        return null;
    }

}