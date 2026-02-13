package com.avanzada.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter
@ToString
public class TodoDto {

    private Integer id;
    private Integer userId;
    private String title;
    private Boolean completed;

    private UserDto user;
}
