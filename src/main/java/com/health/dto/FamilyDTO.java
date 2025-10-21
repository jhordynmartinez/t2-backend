package com.health.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class FamilyDTO {
    @EqualsAndHashCode.Include
    private Integer idFamily;
    private String name;
    private String description;
}