package com.stevekiet.practice.timesheet.validation;

import com.stevekiet.practice.timesheet.dto.request.TimesheetSearchRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, TimesheetSearchRequest> {
    @Override
    public boolean isValid(TimesheetSearchRequest request, ConstraintValidatorContext constraintValidatorContext) {
        if (request.getFromDate() == null || request.getToDate() == null) {
            return true;
        }

        return !request.getFromDate().isAfter(request.getToDate());
    }
}

