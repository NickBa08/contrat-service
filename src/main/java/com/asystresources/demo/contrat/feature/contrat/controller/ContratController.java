package com.asystresources.demo.contrat.feature.contrat.controller;

import com.asystresources.demo.common.response.ApiResponse;
import com.asystresources.demo.contrat.feature.contrat.dto.ContratDto;
import com.asystresources.demo.contrat.feature.contrat.service.ContratService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/contrats")
public class ContratController {

    private final ContratService contratService;

    public ContratController(ContratService contratService) {
        this.contratService = contratService;
    }

    @GetMapping
    public ApiResponse<List<ContratDto>> findAll() {
        return ApiResponse.ok(contratService.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<ContratDto> findById(@PathVariable Long id) {
        ContratDto contrat = contratService.findById(id);
        return contrat == null ? ApiResponse.notFound("Contrat " + id + " introuvable") : ApiResponse.ok(contrat);
    }
}
