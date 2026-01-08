package com.dockertest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class ResponseUserDetails {
    private long id;
    private String name;
    private String email;
    private String password;
    private List<ResponseTodoDto> todoDtoList;
}
