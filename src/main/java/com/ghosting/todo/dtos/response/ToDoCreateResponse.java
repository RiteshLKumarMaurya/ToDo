package com.ghosting.todo.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ToDoCreateResponse {
    private boolean error;
    private int statusCode;
    private Instant occurTime;
    private String message;
}
