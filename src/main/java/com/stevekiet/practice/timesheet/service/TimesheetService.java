package com.stevekiet.practice.timesheet.service;

import com.stevekiet.practice.timesheet.dto.TimesheetDTO;
import com.stevekiet.practice.timesheet.dto.request.TimesheetSearchRequest;
import com.stevekiet.practice.timesheet.entity.Timesheet;
import com.stevekiet.practice.timesheet.specification.SearchOperation;
import org.springframework.data.domain.Page;

import java.time.LocalDate;


public interface TimesheetService {
    Timesheet createTimesheet(TimesheetDTO timesheet);

    Page<TimesheetDTO> searchTimeSheet(TimesheetSearchRequest timesheetSearchRequest);
}
