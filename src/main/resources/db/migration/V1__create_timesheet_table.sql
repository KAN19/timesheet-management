CREATE TABLE timesheet (
                           id BIGINT NOT NULL AUTO_INCREMENT,
                           worker_id BIGINT NOT NULL,
                           project_id BIGINT NOT NULL,
                           work_date DATE NOT NULL,
                           hours DECIMAL(5,2) NOT NULL,
                           PRIMARY KEY (id, work_date)
)
    PARTITION BY RANGE (YEAR(work_date)) (
    PARTITION p2023 VALUES LESS THAN (2024),
    PARTITION p2024 VALUES LESS THAN (2025),
    PARTITION pmax VALUES LESS THAN MAXVALUE
);
