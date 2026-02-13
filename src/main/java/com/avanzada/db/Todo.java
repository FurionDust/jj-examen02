package com.avanzada.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "todos")
@Getter @Setter
@ToString
public class Todo {

    @Id
    private Integer id;

    private Integer userId;

    private String title;

    private Boolean completed;
}