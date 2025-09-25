package com.stevekiet.practice.timesheet.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TimesheetDTO {

    @NotNull(message = "workerId required!")
    private Long workerId;

    @NotNull(message = "projectId required!!")
    private Long projectId;

    @NotNull(message = "workDate required!!")
    private LocalDate workDate;

    private Double hours;
}
