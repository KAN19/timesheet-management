package com.stevekiet.practice.timesheet.mapper;

import com.stevekiet.practice.timesheet.dto.TimesheetDTO;
import com.stevekiet.practice.timesheet.entity.Timesheet;

public class TimesheetMapper {
    public static Timesheet toTimeSheetEntity(TimesheetDTO timesheet) {
        return Timesheet.builder()
                .projectId(timesheet.getProjectId())
                .workerId(timesheet.getWorkerId())
                .hours(timesheet.getHours())
                .workDate(timesheet.getWorkDate())
                .build();
    }

    public static TimesheetDTO toTimeSheetDTO(Timesheet timesheet) {
        return TimesheetDTO.builder()
                .projectId(timesheet.getProjectId())
                .workerId(timesheet.getWorkerId())
                .hours(timesheet.getHours())
                .workDate(timesheet.getWorkDate())
                .build();
    }
}
