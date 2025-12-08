package com.fernando.recicla365.recicla365.controller;

import com.fernando.recicla365.recicla365.dto.DashboardDTO;
import com.fernando.recicla365.recicla365.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<DashboardDTO>> obterDados() {
        return ResponseEntity.ok(service.buscarDadosDashboard());
    }
}