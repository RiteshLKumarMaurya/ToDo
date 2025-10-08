package com.ghosting.todo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

import javax.annotation.processing.Generated;
import java.time.Instant;

@Entity
@Data
public class ToDo {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String title;
    private String content;

    private Instant createdAt;
    private Instant updatedAt;
    private Instant deletedAt;

    private String deletionReason;

}
