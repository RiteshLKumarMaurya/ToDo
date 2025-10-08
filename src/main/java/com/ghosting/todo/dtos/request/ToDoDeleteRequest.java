package com.ghosting.todo.dtos.request;

import lombok.Data;

@Data
public class ToDoDeleteRequest {
    private String deletionReason;
}
