package com.example.todo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Schema(
        name = "User registration dto"
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegistrationDto {

    @Schema(description = "User Name")
    private String name;
    @Schema(description = "User Email")
    private String email;
    @Schema(description = "user Password")
    private String password;
    @Schema(description = "Todo list")
    private List<TodoDto> todoDtoList;
}
