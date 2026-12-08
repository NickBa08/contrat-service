package com.asystresources.demo.contrat.feature.contrat.service;

import com.asystresources.demo.contrat.feature.contrat.dto.ContratDto;
import java.util.List;

public interface ContratService {

    List<ContratDto> findAll();

    ContratDto findById(Long id);
}
