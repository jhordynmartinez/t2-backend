package com.health.service.implementation;

import com.health.model.Product;
import com.health.repository.IGenericRepository;
import com.health.repository.IProductRepository;
import com.health.service.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// CORRECCIÓN: Se quita el DTO de la firma genérica
@Service
@RequiredArgsConstructor
public class ProductService extends GenericService<Product, Integer> implements IProductService {

    private final IProductRepository repo;

    @Override
    protected IGenericRepository<Product, Integer> getRepo() {
        return repo;
    }
}