package com.green_india.taskflow.model;

import java.time.LocalDate;
import java.util.UUID;

import lombok.Data;

@Data
public class UpdateTaskBody {
    private String title;
    private String description;
    private String status;
    private String priority;
    private UUID assigneeId;
    private LocalDate dueDate;
}
