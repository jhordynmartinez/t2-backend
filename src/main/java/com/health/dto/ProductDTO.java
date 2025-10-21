package com.health.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ProductDTO {

    @EqualsAndHashCode.Include
    private Integer idProduct;

    @NotEmpty
    @Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters")
    private String name;

    @NotEmpty
    @Size(min = 3, max = 250, message = "Description must be between 3 and 250 characters")
    private String description;

    @NotEmpty
    @Size(min = 3, max = 50, message = "Presentation must be between 3 and 50 characters")
    private String presentation;

    @NotNull
    @Min(value = 0, message = "Price must be a positive value")
    private Double unitPrice;

    @NotNull
    @Min(value = 0, message = "Stock must be a positive value or zero")
    private Integer stock;

    @Future(message = "The expiration date must be in the future")
    private LocalDate expired;

    @NotNull
    private CategoryDTO category;

    @NotNull
    private FamilyDTO family;

    @NotNull
    private LaboratoryDTO laboratory;
}