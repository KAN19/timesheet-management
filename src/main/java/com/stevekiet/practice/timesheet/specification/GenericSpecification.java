package com.stevekiet.practice.timesheet.specification;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

public class GenericSpecification<T> implements Specification<T> {

    private final FilterCriteria filterCriteria;

    public GenericSpecification(FilterCriteria filterCriteria) {
        this.filterCriteria = filterCriteria;
    }

    @Override
    public Predicate toPredicate(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        switch (filterCriteria.getOperation()) {
            case EQUAL:
                return cb.equal(root.get(filterCriteria.getField()), filterCriteria.getValue());

            case NOT_EQUAL:
                return cb.notEqual(root.get(filterCriteria.getField()), filterCriteria.getValue());

            case GREATER_THAN:
                return cb.greaterThan(root.get(filterCriteria.getField()), (Comparable) filterCriteria.getValue());

            case LESS_THAN:
                return cb.lessThan(root.get(filterCriteria.getField()), (Comparable) filterCriteria.getValue());

            case LIKE:
                return cb.like(cb.lower(root.get(filterCriteria.getField())), "%" + filterCriteria.getValue().toString().toLowerCase() + "%");

            case IN:
                CriteriaBuilder.In<Object> inClause = cb.in(root.get(filterCriteria.getField()));
                for (Object v : (Iterable<?>) filterCriteria.getValue()) {
                    inClause.value(v);
                }
                return inClause;

            case BETWEEN:
                Object[] range = (Object[]) filterCriteria.getValue();
                return cb.between(root.get(filterCriteria.getField()), (Comparable) range[0], (Comparable) range[1]);

            default:
                throw new SpecificationBuilderException("Specification operation not found!!");
        }
    }
}
