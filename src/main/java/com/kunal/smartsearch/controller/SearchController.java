package com.kunal.smartsearch.controller;
import com.kunal.smartsearch.dto.SearchResponse; import com.kunal.smartsearch.service.SearchService; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/search") public class SearchController{private final SearchService service; public SearchController(SearchService service){this.service=service;} @GetMapping public SearchResponse search(@RequestParam String q,@RequestParam(defaultValue="10") int limit){return service.search(q,limit);}}
