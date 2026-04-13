package com.green_india.taskflow.model;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProjectBody {

    @NotBlank(message = "Project name should not be blank")
    private String name;

    private String description;
}
