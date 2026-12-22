package com.developia.hospital.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DoctorRequestDTO {

    @NotBlank(message = "Həkim adı boş ola bilməz")
    private String fullName;
	
    @NotBlank(message = "İxtisasin sahəsi boş ola bilməz dolu olmal;d;r")
    private String specialty;
	
    @NotBlank(message = "Email boş ola bilməz")
    @Email(message = "Düzgün bir email ünvanı daxil edin")
    private String email;
	
    @NotNull(message = "Təcrübə ili daxil edilməlidir")
    private Integer experienceYears;
	
    @NotNull(message = "Bir şöbə seçilməlidir")
    private Long departmentId;
}
