package com.ghosting.todo.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;

@Data
@AllArgsConstructor
public class ToDoDeleteResponse {
    private boolean error;
    private int statusCode;
    private Instant occurTime;
    private String message;
}
