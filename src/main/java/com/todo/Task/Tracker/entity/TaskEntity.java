package com.todo.Task.Tracker.entity;


import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@Data
@Builder
@Document(value="TaskTracker")
public class TaskEntity {
    @Id
    private String task_id;
    private String task_description;
    private String taskStatus;
    private LocalDateTime task_createdAt;
    private LocalDateTime task_updatedAt;
}

