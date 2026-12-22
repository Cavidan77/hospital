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

import com.developia.hospital.dto.DepartmentRequestDTO;
import com.developia.hospital.dto.DepartmentResponseDTO;
import com.developia.hospital.dto.DoctorResponseDTO;
import com.developia.hospital.service.DepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @GetMapping("/{id}")
    public DepartmentResponseDTO getDepartmentById(@PathVariable Long id) {
        return departmentService.getDepartmentById(id);
    }

    @GetMapping("/{id}/doctors")
    public List<DoctorResponseDTO> getDoctorsByDepartment(@PathVariable Long id) {
        return departmentService.getDoctorsByDepartmentId(id);
    }

    @GetMapping("/by-floor")
    public List<DepartmentResponseDTO> getDepartmentsByFloor(@RequestParam Integer floor) {
        return departmentService.getDepartmentsByFloor(floor);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DepartmentResponseDTO createDepartment(@Valid @RequestBody DepartmentRequestDTO requestDTO) {
        return departmentService.createDepartment(requestDTO);
    }

    @PutMapping("/{id}")
    public DepartmentResponseDTO updateDepartment(@PathVariable Long id,@RequestBody DepartmentRequestDTO requestDTO) {
        return departmentService.updateDepartment(id, requestDTO);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable Long id) {
        departmentService.deleteDepartment(id);
    }
}