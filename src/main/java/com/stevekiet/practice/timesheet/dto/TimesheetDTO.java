package com.stevekiet.practice.timesheet.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Builder
@Data
public class TimesheetDTO {

    @NotNull(message = "workerId required!")
    @Schema(description = "Worker ID", example = "101")
    private Long workerId;

    @NotNull(message = "projectId required!!")
    @Schema(description = "Project ID", example = "55")
    private Long projectId;

    @NotNull(message = "workDate required!!")
    @Schema(description = "Date of work", example = "2024-01-01")
    private LocalDate workDate;

    @Schema(description = "Number of hours worked", example = "8.0")
    private Double hours;

}
