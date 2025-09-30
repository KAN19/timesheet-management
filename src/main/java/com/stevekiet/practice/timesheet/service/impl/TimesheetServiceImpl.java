package com.stevekiet.practice.timesheet.service.impl;

import com.stevekiet.practice.timesheet.dto.TimesheetDTO;
import com.stevekiet.practice.timesheet.dto.request.TimesheetSearchRequest;
import com.stevekiet.practice.timesheet.entity.Timesheet;
import com.stevekiet.practice.timesheet.mapper.TimesheetMapper;
import com.stevekiet.practice.timesheet.repository.TimesheetRepository;
import com.stevekiet.practice.timesheet.service.TimesheetService;
import com.stevekiet.practice.timesheet.specification.SearchOperation;
import com.stevekiet.practice.timesheet.specification.SpecificationBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;


@Service
public class TimesheetServiceImpl implements TimesheetService {
    private final Logger log = LoggerFactory.getLogger(TimesheetServiceImpl.class);

    private final ApplicationEventPublisher events;

    private final TimesheetRepository timesheetRepository;

    public TimesheetServiceImpl(ApplicationEventPublisher events, TimesheetRepository timesheetRepository) {
        this.events = events;
        this.timesheetRepository = timesheetRepository;
    }

    @Override
    public Timesheet createTimesheet(TimesheetDTO timesheet) {
        Timesheet timeSheetEntity = TimesheetMapper.toTimeSheetEntity(timesheet);
        log.info("Creating Timesheet {}", timeSheetEntity);
        events.publishEvent(timeSheetEntity);
        return timesheetRepository.save(timeSheetEntity);
    }

    @Override
    public Page<TimesheetDTO> searchTimeSheet(TimesheetSearchRequest request) {
        SpecificationBuilder<Timesheet> builder = new SpecificationBuilder<>();

        builder.and("workDate", new Object[]{request.getFromDate(), request.getToDate()}, SearchOperation.BETWEEN);

        if (request.getWorkerId() != null) {
            builder.and("workerId", request.getWorkerId(), SearchOperation.EQUAL);
        }

        if (request.getProjectId() != null) {
            builder.and("projectId", request.getProjectId(), SearchOperation.EQUAL);
        }

        Specification<Timesheet> spec = builder.build();
        Page<Timesheet> all = timesheetRepository.findAll(spec, PageRequest.of(request.getPage(), request.getSize()));

        return all.map(TimesheetMapper::toTimeSheetDTO);
    }
}
