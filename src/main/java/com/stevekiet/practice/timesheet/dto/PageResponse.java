package com.stevekiet.practice.timesheet.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.data.domain.Page;

import java.util.List;

@Data
public class PageResponse<T> {

    @Schema(description = "List of items on the current page")
    private List<T> items;

    @Schema(description = "Current page number (0-based)", example = "0")
    private int page;

    @Schema(description = "Size of the page", example = "10")
    private int size;

    @Schema(description = "Total number of items", example = "42")
    private int totalItems;

    @Schema(description = "Total number of pages", example = "5")
    private int totalPages;

    public PageResponse(List<T> items, int page, int size, int totalItems, int totalPages) {
        this.items = items;
        this.page = page;
        this.size = size;
        this.totalItems = totalItems;
        this.totalPages = totalPages;
    }

    public static <T> PageResponse<T> buildPageResponse(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),         // current page index (0-based)
                page.getSize(),           // page size
                (int) page.getTotalElements(),  // total items across all pages
                page.getTotalPages()      // total number of pages
        );
    }

}
