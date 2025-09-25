package com.stevekiet.practice.timesheet.controller;

import com.stevekiet.practice.timesheet.dto.BaseResponse;
import com.stevekiet.practice.timesheet.dto.PageResponse;
import com.stevekiet.practice.timesheet.dto.TimesheetDTO;
import com.stevekiet.practice.timesheet.entity.Timesheet;
import com.stevekiet.practice.timesheet.service.TimesheetService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api")
public class TimesheetController {

    private final TimesheetService timesheetService;

    public TimesheetController(TimesheetService timesheetService) {
        this.timesheetService = timesheetService;
    }

    @PostMapping("/v1/timesheets")
    public ResponseEntity<BaseResponse<?>> createTimesheet(@RequestBody TimesheetDTO timesheet) {
        Timesheet newTimesheet = timesheetService.createTimesheet(timesheet);
        BaseResponse<Timesheet> data = BaseResponse.success(newTimesheet, "create timesheet successfully!");
        return ResponseEntity.status(HttpStatus.CREATED).body(data);
    }
}

