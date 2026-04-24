package dev.fabiosimones.controller;

import dev.fabiosimones.dto.SearchResponseDto;
import dev.fabiosimones.service.SearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "*")
public class SearchController {

    private final SearchService searchService;

    public SearchController(SearchService searchService) {
        this.searchService = searchService;
    }

    @GetMapping
    public ResponseEntity<SearchResponseDto> search(
            @RequestParam(required = false, defaultValue = "") String term
    ) {
        SearchResponseDto response = searchService.search(term);
        return ResponseEntity.ok(response);
    }
}