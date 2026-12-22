package com.developia.hospital.dto;

import lombok.Data;

@Data
public class DepartmentResponseDTO {
    private Long id;
    private String name;
    private Integer floor;
    private String description;
}
