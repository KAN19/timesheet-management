package com.stevekiet.practice.timesheet.service.impl;

import com.stevekiet.practice.timesheet.dto.PageResponse;
import com.stevekiet.practice.timesheet.dto.TimesheetDTO;
import com.stevekiet.practice.timesheet.entity.Timesheet;
import com.stevekiet.practice.timesheet.mapper.TimesheetMapper;
import com.stevekiet.practice.timesheet.repository.TimesheetRepository;
import com.stevekiet.practice.timesheet.service.TimesheetService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;


@Service
public class TimesheetServiceImpl implements TimesheetService {
    private final Logger log = LoggerFactory.getLogger(TimesheetServiceImpl.class);


    private final TimesheetRepository timesheetRepository;

    public TimesheetServiceImpl(TimesheetRepository timesheetRepository) {
        this.timesheetRepository = timesheetRepository;
    }

    @Override
    public Timesheet createTimesheet(TimesheetDTO timesheet) {
        Timesheet timeSheetEntity = TimesheetMapper.toTimeSheetEntity(timesheet);
        log.info("Creating Timesheet {}", timeSheetEntity);
        return timesheetRepository.save(timeSheetEntity);
    }


}
