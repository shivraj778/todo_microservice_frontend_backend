package com.dockertest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(name = "Todo",
        description = "schema to hold todo information")
public class TodoDto {

    @Schema(description = "Todo title",example = "learn java")
    @NotEmpty(message = "title should not be null")
    @Size(min =4, max = 30, message = "the length of title should be 4 to 30")
    private String title;

    @Schema(description = "description", example = "learning java 8")
    @NotEmpty(message = "description should not be null")
    @Size(min = 5, max = 50,message = "length should be between 5 to 50")
    private String description;

    @Schema(description = "todo is completed or not", example = "true or false")

    private boolean completed;

    @Schema(description = "todo is completed or not", example = "true or false")
    private long userId;
}
