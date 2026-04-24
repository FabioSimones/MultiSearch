package dev.fabiosimones.dto;

import java.util.List;

public record SearchGroupDto(
        String type,
        String label,
        Integer count,
        List<SearchItemDto> items
) {
}
