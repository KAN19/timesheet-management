package com.stevekiet.practice.timesheet.specification;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
public class GenericSpecificationTests {
    @Autowired
    private FakeEntityRepository repository;

    @BeforeEach
    void setup() {
        repository.deleteAll();
        repository.save(new FakeEntity("Alice", 25, LocalDate.of(2024, 1, 1)));
        repository.save(new FakeEntity("Bob", 30, LocalDate.of(2024, 2, 1)));
        repository.save(new FakeEntity("Charlie", 35, LocalDate.of(2023, 12, 31)));
        repository.save(new FakeEntity("David", 40, LocalDate.of(2024, 6, 15)));
    }

    @Test
    void testEqualFilter() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("name", "Alice", SearchOperation.EQUAL);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).hasSize(1).extracting(FakeEntity::getName).containsExactly("Alice");
    }

    @Test
    void testGreaterThanFilter() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("age", 28, SearchOperation.GREATER_THAN);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).extracting(FakeEntity::getName).containsExactlyInAnyOrder("Bob", "Charlie", "David");
    }

    @Test
    void testLessThanFilter() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("age", 28, SearchOperation.LESS_THAN);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).hasSize(1).extracting(FakeEntity::getName).containsExactly("Alice");
    }

    @Test
    void testBetweenDates() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("createdDate", new Object[]{LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31)}, SearchOperation.BETWEEN);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).hasSize(3).extracting(FakeEntity::getName).containsExactlyInAnyOrder("Alice", "Bob", "David");
    }

    @Test
    void testLikeFilter() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("name", "li", SearchOperation.LIKE);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).hasSize(2).extracting(FakeEntity::getName).containsExactly("Alice", "Charlie");
    }

    @Test
    void testInFilter() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("age", List.of(25, 26, 27), SearchOperation.IN);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).hasSize(1).extracting(FakeEntity::getName).containsExactly("Alice");
    }

    @Test
    void testOrCondition() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("age", 25, SearchOperation.EQUAL);
        builder.or("name", "Bob", SearchOperation.EQUAL);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).hasSize(2).extracting(FakeEntity::getName).containsExactly("Alice", "Bob");
    }

    @Test
    void testEqualAndGreaterThan() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("name", "Alice", SearchOperation.EQUAL)
                .and("age", 20, SearchOperation.GREATER_THAN);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).hasSize(1).extracting(FakeEntity::getName).containsExactly("Alice");
    }

    @Test
    void testLikeAndBetweenDates() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("name", "a", SearchOperation.LIKE) // matches Alice, Charlie, David
                .and("createdDate",
                        new Object[]{LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31)},
                        SearchOperation.BETWEEN);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).extracting(FakeEntity::getName)
                .containsExactlyInAnyOrder("Alice", "David");
    }

    @Test
    void testInAndBetween() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("name", List.of("Alice", "Charlie", "David"), SearchOperation.IN)
                .and("createdDate",
                        new Object[]{LocalDate.of(2023, 1, 1), LocalDate.of(2023, 12, 31)},
                        SearchOperation.BETWEEN);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).extracting(FakeEntity::getName)
                .containsExactly("Charlie");
    }

    @Test
    void testNotEqualAndGreaterThan() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("name", "Alice", SearchOperation.NOT_EQUAL)
                .and("age", 30, SearchOperation.GREATER_THAN);

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).extracting(FakeEntity::getName)
                .containsExactlyInAnyOrder("David", "Charlie");
    }


    @Test
    void testComplexOrAndCombination() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("age", 40, SearchOperation.EQUAL)             // David
                .or("createdDate",
                        new Object[]{LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31)},
                        SearchOperation.BETWEEN);                      // Alice, Bob, David

        List<FakeEntity> results = repository.findAll(builder.build());
        assertThat(results).extracting(FakeEntity::getName)
                .containsExactlyInAnyOrder("Alice", "Bob", "David");
    }

    @Test
    void testPaginationFirstPage() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("createdDate",
                new Object[]{LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31)},
                SearchOperation.BETWEEN);

        Page<FakeEntity> results = repository.findAll(builder.build(),
                PageRequest.of(0, 2, Sort.by("age").ascending())
        );

        assertThat(results.getContent()).hasSize(2);
        assertThat(results.getContent().get(0).getName()).isEqualTo("Alice");
        assertThat(results.getContent().get(1).getName()).isEqualTo("Bob");
        assertThat(results.getTotalElements()).isEqualTo(3);  // Alice, Bob, David
        assertThat(results.getTotalPages()).isEqualTo(2);
    }

    @Test
    void testPaginationSecondPage() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("createdDate",
                new Object[]{LocalDate.of(2024, 1, 1), LocalDate.of(2024, 12, 31)},
                SearchOperation.BETWEEN);

        Page<FakeEntity> page = repository.findAll(
                builder.build(),
                PageRequest.of(1, 2, Sort.by("age").ascending())
        );

        assertThat(page.getContent()).hasSize(1);
        assertThat(page.getContent().get(0).getName()).isEqualTo("David");  // age 40
        assertThat(page.getTotalElements()).isEqualTo(3);
        assertThat(page.getTotalPages()).isEqualTo(2);
    }

    @Test
    void testPaginationWithFilterAndSortDesc() {
        SpecificationBuilder<FakeEntity> builder = new SpecificationBuilder<>();
        builder.and("name", "a", SearchOperation.LIKE); // Alice, Charlie, David

        Page<FakeEntity> page = repository.findAll(
                builder.build(),
                PageRequest.of(0, 2, Sort.by("age").descending())
        );

        assertThat(page.getContent()).hasSize(2);
        assertThat(page.getContent().get(0).getName()).isEqualTo("David");   // age 40
        assertThat(page.getContent().get(1).getName()).isEqualTo("Charlie"); // age 35
        assertThat(page.getTotalElements()).isEqualTo(3);
        assertThat(page.getTotalPages()).isEqualTo(2);
    }
}
