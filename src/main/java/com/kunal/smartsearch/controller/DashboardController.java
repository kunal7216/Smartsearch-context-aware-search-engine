package com.kunal.smartsearch.controller;
import com.kunal.smartsearch.dto.DashboardResponse; import com.kunal.smartsearch.service.DashboardService; import org.springframework.web.bind.annotation.*;
@RestController public class DashboardController{private final DashboardService service; public DashboardController(DashboardService service){this.service=service;} @GetMapping("/api/dashboard") public DashboardResponse dashboard(){return service.dashboard();}}
