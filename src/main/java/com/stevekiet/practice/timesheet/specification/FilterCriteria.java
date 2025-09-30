package com.stevekiet.practice.timesheet.specification;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class FilterCriteria {
    private String field;
    private Object value;
    private SearchOperation operation;
    private boolean orPredicate;
}
