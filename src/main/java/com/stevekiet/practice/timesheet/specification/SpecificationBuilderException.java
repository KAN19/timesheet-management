package com.stevekiet.practice.timesheet.specification;

public class SpecificationBuilderException extends RuntimeException {
    public SpecificationBuilderException() {
        super();
    }

    public SpecificationBuilderException(String message) {
        super(message);
    }

    public SpecificationBuilderException(String message, Throwable cause) {
        super(message, cause);
    }

    public SpecificationBuilderException(Throwable cause) {
        super(cause);
    }
}
