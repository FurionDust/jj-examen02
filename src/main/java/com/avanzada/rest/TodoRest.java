package com.avanzada.rest;

import com.avanzada.dto.TodoDto;
import com.avanzada.servicios.ServicioTodos;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;

@Path("/todos")
@ApplicationScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TodoRest {

    @Inject
    ServicioTodos servicio;

    @GET
    public Response findAll() {
        return Response.ok(servicio.findAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Integer id) {
        return servicio.findById(id)
                .map(dto -> Response.ok(dto).build())
                .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }

    @POST
    public Response create(TodoDto dto) {
        if (dto.getId() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("id es requerido").build();
        }
        servicio.create(dto);
        return Response.created(URI.create("/todos/" + dto.getId())).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") Integer id, TodoDto dto) {
        boolean ok = servicio.update(id, dto);
        return ok ? Response.ok().build() : Response.status(Response.Status.NOT_FOUND).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") Integer id) {
        boolean ok = servicio.delete(id);
        return ok ? Response.noContent().build() : Response.status(Response.Status.NOT_FOUND).build();
    }
}
