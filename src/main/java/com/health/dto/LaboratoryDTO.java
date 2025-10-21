package com.health.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class LaboratoryDTO {
    @EqualsAndHashCode.Include
    private Integer idLaboratory;

    @NotEmpty
    @Size(min = 3, max = 50)
    private String name;

    private String address;
    private String phone;

    @Email
    private String email;
}