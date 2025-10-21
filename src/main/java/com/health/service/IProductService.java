package com.health.service;

import com.health.model.Product;

// CORRECCIÓN: Se quita el DTO de la firma genérica
public interface IProductService extends IGenericService<Product, Integer> {
}