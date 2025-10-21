package com.health.service;

import com.health.model.Category;

// CORRECCIÓN: Se quita el DTO de la firma genérica
public interface ICategoryService extends IGenericService<Category, Integer> {
}