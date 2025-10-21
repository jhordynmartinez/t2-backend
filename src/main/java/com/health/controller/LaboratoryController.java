package com.health.controller;

import com.health.dto.LaboratoryDTO;
import com.health.service.ILaboratoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/laboratories")
public class LaboratoryController {

    private final ILaboratoryService service;
    private final ModelMapper mapper;

    public LaboratoryController(ILaboratoryService service, @Qualifier("defaultMapper") ModelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<LaboratoryDTO>> findAll() throws Exception {
        List<LaboratoryDTO> list = service.findAll().stream()
                .map(e -> mapper.map(e, LaboratoryDTO.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
}
