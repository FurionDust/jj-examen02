package com.avanzada.rest;

import com.avanzada.dto.UserDto;
import com.avanzada.client.UsersRestClient;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserRest {

    @Inject
    @RestClient
    UsersRestClient usersClient;

    @GET
    @Path("/{userId}")
    public Response findById(@PathParam("userId") Integer userId) {
        try {
            UserDto user = usersClient.findById(userId);
            return Response.ok(user).build();
        } catch (Exception e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\": \"Usuario no encontrado\"}")
                    .build();
        }
    }

    @GET
    public Response findAll() {
        try {
            List<UserDto> users = usersClient.findAll();
            return Response.ok(users).build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\": \"Error al obtener usuarios\"}")
                    .build();
        }
    }
}