package com.developia.hospital.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.developia.hospital.dto.DoctorRequestDTO;
import com.developia.hospital.dto.DoctorResponseDTO;
import com.developia.hospital.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public List<DoctorResponseDTO> getAllDoctors() {
        return doctorService.getAllDoctors();
    }

    @GetMapping("/{id}")
    public DoctorResponseDTO getDoctorById(@PathVariable Long id) {
        return doctorService.getDoctorById(id);
    }

    @GetMapping("/search")
    public List<DoctorResponseDTO> searchDoctorsByName(@RequestParam String name) {
        return doctorService.searchByName(name);
    }

    @GetMapping("/specialty")
    public List<DoctorResponseDTO> getDoctorsBySpecialty(@RequestParam String specialty) {
        return doctorService.getDoctorsBySpecialty(specialty);
    }

    @GetMapping("/experience")
    public List<DoctorResponseDTO> getDoctorsByExperienceGreaterThan(@RequestParam Integer years) {
        return doctorService.getDoctorsByExperienceGreaterThan(years);
    }

    @GetMapping("/top5")
    public List<DoctorResponseDTO> getTop5MostExperiencedDoctors() {
        return doctorService.getTop5MostExperiencedDoctors();
    }

    @GetMapping("/count")
    public long countAllDoctors() {
        return doctorService.countAllDoctors();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DoctorResponseDTO createDoctor(@RequestBody DoctorRequestDTO requestDTO) {
        return doctorService.createDoctor(requestDTO);
    }

    @PutMapping("/{id}")
    public DoctorResponseDTO updateDoctor(@PathVariable Long id,@RequestBody DoctorRequestDTO requestDTO) {
        return doctorService.updateDoctor(id, requestDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);
    }
}