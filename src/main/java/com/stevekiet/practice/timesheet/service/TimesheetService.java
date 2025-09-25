package com.stevekiet.practice.timesheet.service;

import com.stevekiet.practice.timesheet.dto.TimesheetDTO;
import com.stevekiet.practice.timesheet.entity.Timesheet;


public interface TimesheetService {
    Timesheet createTimesheet(TimesheetDTO timesheet);
}
