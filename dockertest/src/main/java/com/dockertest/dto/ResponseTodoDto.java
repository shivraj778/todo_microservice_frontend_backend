package com.dockertest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ResponseTodoDto {
    private long id;
    private String title;
    private String description;
    private boolean completed;
    private long userId;
}
