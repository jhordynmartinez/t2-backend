package com.health.service;

import com.health.model.Family;

// CORRECCIÓN: Se quita el DTO de la firma genérica
public interface IFamilyService extends IGenericService<Family, Integer> {
}