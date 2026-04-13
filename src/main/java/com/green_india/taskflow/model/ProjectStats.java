package com.green_india.taskflow.model;

import java.util.Map;
import lombok.Data;

@Data
public class ProjectStats {
    private Map<String, Long> byStatus;
    private Map<String, Long> byAssignee;
}
