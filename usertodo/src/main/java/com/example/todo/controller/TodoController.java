package com.example.todo.controller;

import com.example.todo.dto.*;
import com.example.todo.service.TodoService;
import com.example.todo.constat.ResponseConstant;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@Validated
@RequestMapping(path = "/todo",produces = {MediaType.APPLICATION_JSON_VALUE})
@CrossOrigin("*")
public class TodoController {
    private final TodoService todoService;


    private final CacheManager cacheManager;

    public TodoController(TodoService todoService, CacheManager cacheManager) {
        this.todoService = todoService;
        this.cacheManager = cacheManager;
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
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createUserAccount(@Valid @RequestBody UserRegistrationDto userRegistrationDto) {
        boolean userAdded = todoService.addUser(userRegistrationDto);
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
    @PostMapping("/addTodo/{id}")
    public ResponseEntity<ResponseDto> addTodo(@RequestBody @Valid TodoDto todoDto,@PathVariable long id) {
        todoService.addTodo(String.valueOf(id),todoDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(ResponseConstant.STATUS_201,ResponseConstant.MESSAGE_201));
    }

    @GetMapping("/get/todos/{id}")
    public ResponseEntity<List<ResponseTodoDto>> getToDoList(@PathVariable String id) {
        List<ResponseTodoDto> list = todoService.getByUserId(id);
        return ResponseEntity.status(HttpStatus.OK).body(list);
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<ResponseUserDetails> getUserDetails(@PathVariable long id) {
        return ResponseEntity.status(HttpStatus.OK).body(todoService.findUserDetailsById(id));
    }

    @PostMapping("/login")
    public ResponseEntity<Long> getUerId(@RequestBody LoginDto loginDto) {
        return ResponseEntity.status(HttpStatus.OK).body(todoService.getUserIdByUserName(loginDto));
    }

    @GetMapping("/cache/responseDto")
    public Map<Object, Object> getCacheEntries() {

        Cache cache = cacheManager.getCache("responseDto");

        if (cache == null) {
            throw new RuntimeException("Cache not found");
        }

        Object nativeCache = cache.getNativeCache();

        if (nativeCache instanceof ConcurrentHashMap<?, ?> map) {
            return new HashMap<>(map);
        }

        throw new RuntimeException("Unsupported cache type");
    }


}
