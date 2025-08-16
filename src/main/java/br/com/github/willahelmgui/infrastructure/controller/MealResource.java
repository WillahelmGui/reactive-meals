package br.com.github.willahelmgui.infrastructure.controller;

import br.com.github.willahelmgui.application.service.MealService;
import br.com.github.willahelmgui.infrastructure.controller.dto.MealDto;
import io.smallrye.common.annotation.NonBlocking;
import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.resteasy.reactive.server.ServerExceptionMapper;

@Path("/meal")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MealResource {

    @Inject
    MealService mealService;

    @GET
    @NonBlocking
    @Path(value = "/{id}")
    public Uni<Response> getMealByName(String id) {
        return Uni.createFrom().item(mealService.getMealByName(id))
                .map(meal -> Response.status(200).entity(meal).build())
                .log();
    }

    @POST
    @NonBlocking
    public Uni<Response> insertMeal(MealDto mealDto) {
        return Uni.createFrom().voidItem()
                .invoke(voidItem -> mealService.insertMeal(mealDto))
                .map(voidItem -> Response.status(201).entity("Meal inserted!").build())
                .log();
    }

    @DELETE
    @Path("/{id}")
    @NonBlocking
    public Uni<Response> deleteMeal(String id) {
        return Uni.createFrom()
                .voidItem()
                .invoke(() -> mealService.deleteMeal(id))
                .map(unused -> Response.status(200).entity("Meal deleted!").build())
                .log();
    }

    @ServerExceptionMapper(Exception.class)
    public Response handleErrors(Exception exception) {
        return Response.status(500)
                .entity(exception.getMessage())
                .build();
    }
}

