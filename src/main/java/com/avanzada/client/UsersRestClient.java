package com.avanzada.client;

import com.avanzada.dto.UserDto;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import java.util.List;

@Path("/users")
@RegisterRestClient(configKey = "users-api")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface UsersRestClient {

    @GET
    @Path("/{userId}")
    UserDto findById(@PathParam("userId") Integer userId);

    @GET
    List<UserDto> findAll();
}
