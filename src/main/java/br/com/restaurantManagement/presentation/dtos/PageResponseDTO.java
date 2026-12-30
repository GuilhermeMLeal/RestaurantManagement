package br.com.restaurantManagement.presentation.dtos;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

public record PageResponseDTO<T>(
        @Schema(description = "Page content") List<T> content,
        @Schema(example = "0") int page,
        @Schema(example = "10") int size,
        @Schema(example = "25") long totalElements,
        @Schema(example = "3") int totalPages,
        @Schema(example = "true") boolean first,
        @Schema(example = "false") boolean last) {

    public static <T> PageResponseDTO<T> of(
            List<T> content,
            int page,
            int size,
            long totalElements) {

        int totalPages = (int) Math.ceil((double) totalElements / size);

        return new PageResponseDTO<>(
                content,
                page,
                size,
                totalElements,
                totalPages,
                page == 0,
                page >= totalPages - 1);
    }
}