package com.health.controller;

import com.health.dto.CategoryDTO;
import com.health.service.ICategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final ICategoryService service;
    private final ModelMapper mapper;

    public CategoryController(ICategoryService service, @Qualifier("defaultMapper") ModelMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<CategoryDTO>> findAll() throws Exception {
        List<CategoryDTO> list = service.findAll().stream()
                .map(e -> mapper.map(e, CategoryDTO.class))
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }
}