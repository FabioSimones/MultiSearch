package dev.fabiosimones.dto;

import java.util.List;

public record SearchResponseDto(
        String term,
        Integer total,
        List<SearchGroupDto> groups
) {
}
