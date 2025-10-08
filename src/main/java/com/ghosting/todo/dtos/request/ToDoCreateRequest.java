package com.ghosting.todo.dtos.request;

import lombok.Data;

import java.time.Instant;

@Data
public class ToDoCreateRequest {

    private String title;
    private String content;

}
