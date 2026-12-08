package com.asystresources.demo.contrat.feature.contrat.service;

import com.asystresources.demo.contrat.feature.contrat.dto.ContratDto;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Données en mémoire pour l'exemple (pas de base de données).
 */
@Service
public class ContratServiceImpl implements ContratService {

    private final List<ContratDto> contrats = List.of(
            new ContratDto(1L, 1L, "Automobile"),
            new ContratDto(2L, 2L, "Incendie"));

    @Override
    public List<ContratDto> findAll() {
        return contrats;
    }

    @Override
    public ContratDto findById(Long id) {
        return contrats.stream().filter(x -> x.getId().equals(id)).findFirst().orElse(null);
    }
}
