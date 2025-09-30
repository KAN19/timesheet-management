package com.stevekiet.practice.timesheet.dto.request;

import com.stevekiet.practice.timesheet.validation.ValidDateRange;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@ValidDateRange
public class TimesheetSearchRequest {
    private String projectId;
    private String workerId;

    @NotNull(message = "fromDate is required")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fromDate;

    @NotNull(message = "toDate is required")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate toDate;

    private int page = 0;

    private int size = 10;
}
