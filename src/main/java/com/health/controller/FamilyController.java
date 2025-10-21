package com.health.controller;

import com.health.dto.FamilyDTO;
import com.health.service.IFamilyService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/families")
public class FamilyController {

    private final IFamilyService service;
    private final ModelMapper mapper;

    public FamilyController(IFamilyService service, @Qualifier("defaultMapper") ModelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<FamilyDTO>> findAll() throws Exception {
        List<FamilyDTO> list = service.findAll().stream()
                .map(e -> mapper.map(e, FamilyDTO.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
}