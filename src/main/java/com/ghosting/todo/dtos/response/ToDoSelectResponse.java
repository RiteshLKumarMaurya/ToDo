package com.ghosting.todo.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.Instant;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class ToDoSelectResponse {


    private boolean error;
    private int statusCode;
    private Instant occurTime;
    private String message;

    //also the contents

    private Long id;

    private String title;
    private String content;

    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;

    public ToDoSelectResponse(boolean b, int i, Instant now, String s) {
        this.error=b;
        this.statusCode=i;
        this.occurTime=now;
        this.content=s;
    }
}
