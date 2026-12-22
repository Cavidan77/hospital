package com.developia.hospital.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentRequestDTO {

    @NotBlank(message = "Şöbənin adı boş ola bilməz")
    @Size(min = 2, max = 50, message = "Şöbənin adı minimum 2 v' maximum 50 simvol ola bilər")
    private String name;
	
    @NotNull(message = "Mərtəbə daxil edilməlidi")
    private Integer floor;
	
    private String description;
}
