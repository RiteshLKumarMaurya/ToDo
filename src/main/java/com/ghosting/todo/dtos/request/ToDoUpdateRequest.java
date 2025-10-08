package com.ghosting.todo.dtos.request;


import lombok.Data;

@Data
public class ToDoUpdateRequest {

    private String title;
    private String content;

}
