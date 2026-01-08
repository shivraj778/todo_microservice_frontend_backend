package com.example.todo.dto;

import lombok.Data;

@Data
public class ResponseTodoDto {
    private long id;
    private String title;
    private String description;
    private boolean completed;
    private long userId;
}
