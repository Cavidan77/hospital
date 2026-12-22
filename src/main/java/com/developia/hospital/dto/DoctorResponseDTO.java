package com.developia.hospital.dto;

import lombok.Data;

@Data
public class DoctorResponseDTO {
    private Long id;
    private String fullName;
    private String specialty;
    private String email;
    private Integer experienceYears;
    private Long departmentId;
    private String departmentName;
}
