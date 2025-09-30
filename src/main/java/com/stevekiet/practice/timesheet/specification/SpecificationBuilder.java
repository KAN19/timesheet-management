package com.stevekiet.practice.timesheet.specification;

import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class SpecificationBuilder<T> {
    private final List<FilterCriteria> filterCriteria = new ArrayList<>();

    public SpecificationBuilder<T> and(String filed, Object value, SearchOperation operation) {
        FilterCriteria criteria = new FilterCriteria(filed, value, operation, false);
        filterCriteria.add(criteria);
        return this;
    }

    public SpecificationBuilder<T> or(String filed, Object value, SearchOperation operation) {
        FilterCriteria criteria = new FilterCriteria(filed, value, operation, true);
        filterCriteria.add(criteria);
        return this;
    }

    public Specification<T> build() {
        if (filterCriteria.isEmpty()) return null;

        Specification<T> result = new GenericSpecification<>(filterCriteria.get(0));
        for (int i = 1; i < filterCriteria.size(); i++) {
            FilterCriteria criteria = filterCriteria.get(i);
            Specification<T> spec = new GenericSpecification<>(criteria);
            if (criteria.isOrPredicate()) {
                result = result.or(spec);
            } else {
                result = result.and(spec);
            }
        }

        return result;
    }

}
