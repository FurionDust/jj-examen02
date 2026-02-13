package com.avanzada.servicios;

import com.avanzada.db.Todo;
import com.avanzada.dto.TodoDto;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Produces;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;

@ApplicationScoped
public class MapperService {

    @Produces
    @ApplicationScoped
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        // Configuración para mapear Todo a TodoDto
        mapper.addMappings(new PropertyMap<Todo, TodoDto>() {
            @Override
            protected void configure() {
                map().setId(source.getId());
                map().setUserId(source.getUserId());
                map().setTitle(source.getTitle());
                map().setCompleted(source.getCompleted());
            }
        });

        return mapper;
    }
}