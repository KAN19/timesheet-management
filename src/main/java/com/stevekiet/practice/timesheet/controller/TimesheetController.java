package com.stevekiet.practice.timesheet.controller;

import com.stevekiet.practice.timesheet.dto.BaseResponse;
import com.stevekiet.practice.timesheet.dto.BaseResponsePageTimesheetDTO;
import com.stevekiet.practice.timesheet.dto.PageResponse;
import com.stevekiet.practice.timesheet.dto.TimesheetDTO;
import com.stevekiet.practice.timesheet.dto.request.TimesheetSearchRequest;
import com.stevekiet.practice.timesheet.entity.Timesheet;
import com.stevekiet.practice.timesheet.service.TimesheetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @Operation(
            summary = "Search timesheets",
            description = "Search timesheets by worker, project, and date range with pagination."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Successful search",
            content = @Content(
                    schema = @Schema(implementation = BaseResponsePageTimesheetDTO.class)
            )
    )
    @GetMapping("/v1/timesheets")
    public ResponseEntity<BaseResponse<?>> searchTimesheet(@ModelAttribute @Valid TimesheetSearchRequest request) {
        Page<TimesheetDTO> timesheets = timesheetService.searchTimeSheet(request);
        PageResponse<TimesheetDTO> timesheetPageResponse = PageResponse.buildPageResponse(timesheets);
        BaseResponse<PageResponse<TimesheetDTO>> response =  BaseResponse.success(timesheetPageResponse, "search timesheet successfully!");
        return ResponseEntity.ok().body(response);
    }

}

