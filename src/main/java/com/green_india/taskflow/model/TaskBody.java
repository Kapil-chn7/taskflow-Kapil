package com.green_india.taskflow.model;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TaskBody {

    @NotBlank(message = "Title should not be blank")
    private String title;

    private String description;
    private String priority;
    private UUID assigneeId;
    private LocalDate dueDate;
}
