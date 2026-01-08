package com.dockertest.controller;


import com.dockertest.constat.ResponseConstant;
import com.dockertest.dto.*;
import com.dockertest.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "CRUD REST API for User Account",
        description = "CRUD REST API"
)
@RestController
@Validated
@RequestMapping(path = "/user",produces = {MediaType.APPLICATION_JSON_VALUE})
@CrossOrigin("*")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }


    @Operation(
            summary = "Create User Rest api",
            description = "REST api for create new user"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP status created"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "HTTP status bad request",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createUserAccount(@Valid @RequestBody UserRegistrationDto userRegistrationDto) {
       boolean userAdded =  userService.addUser(userRegistrationDto);
       if (userAdded) {
           return ResponseEntity.status(HttpStatus.CREATED)
                   .body(new ResponseDto(ResponseConstant.STATUS_201,ResponseConstant.MESSAGE_201));
       } else {
           return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                   .body(new ResponseDto(ResponseConstant.STATUS_400, ResponseConstant.MESSAGE_400));

       }
    }

    @Operation(
            summary = "Create Todo Rest api",
            description = "REST api for add  todo"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "HTTP status created"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "HTTP status bad request",
                    content = @Content(
                            schema = @Schema(implementation = ErrorResponseDto.class)
                    )
            )
    })
    @PostMapping("/addTodo")
    public ResponseEntity<ResponseDto> addTodo(@RequestBody @Valid TodoDto todoDto) {
        userService.addTodo(todoDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(ResponseConstant.STATUS_201,ResponseConstant.MESSAGE_201));
    }



    @GetMapping("/get/todos/{id}")
    public ResponseEntity<List<ResponseTodoDto>> getToDoList(@PathVariable String id) {
        List<ResponseTodoDto> list = userService.getByUserId(id);
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseUserDetails> getUserDetails(@PathVariable long id) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.findUserDetailsById(id));
    }

    @PostMapping("/login")
    public ResponseEntity<Long> getUerId(@RequestBody LoginDto loginDto) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserIdByUserName(loginDto.getUsername()));
    }


}
