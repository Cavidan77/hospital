package com.developia.hospital.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.developia.hospital.dto.DepartmentRequestDTO;
import com.developia.hospital.dto.DepartmentResponseDTO;
import com.developia.hospital.dto.DoctorResponseDTO;
import com.developia.hospital.model.Department;
import com.developia.hospital.model.Doctor;
import com.developia.hospital.repository.DepartmentRepository;
import com.developia.hospital.repository.DoctorRepository;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    private DepartmentResponseDTO toResponseDTO(Department department) {
        DepartmentResponseDTO dto = new DepartmentResponseDTO();
        dto.setId(department.getId());
        dto.setName(department.getName());
        dto.setFloor(department.getFloor());
        dto.setDescription(department.getDescription());
        return dto;
    }

    private List<DepartmentResponseDTO> toResponseDTOList(List<Department> departments) {
        List<DepartmentResponseDTO> list = new ArrayList<>();
        for (Department department : departments) {
            list.add(toResponseDTO(department));
        }
        return list;
    }

    private DoctorResponseDTO toDoctorResponseDTO(Doctor doctor) {
        DoctorResponseDTO dto = new DoctorResponseDTO();
        dto.setId(doctor.getId());
        dto.setFullName(doctor.getFullName());
        dto.setSpecialty(doctor.getSpecialty());
        dto.setEmail(doctor.getEmail());
        dto.setExperienceYears(doctor.getExperienceYears());
        if (doctor.getDepartment() != null) {
            dto.setDepartmentId(doctor.getDepartment().getId());
            dto.setDepartmentName(doctor.getDepartment().getName());
        }
        return dto;
    }

    public List<DepartmentResponseDTO> getAllDepartments() {
        return toResponseDTOList(departmentRepository.findAll());
    }

    public DepartmentResponseDTO getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı id: " + id));
        return toResponseDTO(department);
    }

    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO requestDTO) {
        Department department = new Department();
        department.setName(requestDTO.getName());
        department.setFloor(requestDTO.getFloor());
        department.setDescription(requestDTO.getDescription());

        Department saved = departmentRepository.save(department);
        return toResponseDTO(saved);
    }

    public DepartmentResponseDTO updateDepartment(Long id, DepartmentRequestDTO requestDTO) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı id: " + id));

        department.setName(requestDTO.getName());
        department.setFloor(requestDTO.getFloor());
        department.setDescription(requestDTO.getDescription());

        Department updated = departmentRepository.save(department);
        return toResponseDTO(updated);
    }

    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı id: " + id));
        departmentRepository.delete(department);
    }

    public List<DoctorResponseDTO> getDoctorsByDepartmentId(Long id) {
        departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı id: " + id));

        List<Doctor> doctors = doctorRepository.findByDepartmentId(id);
        List<DoctorResponseDTO> list = new ArrayList<>();
        for (Doctor doctor : doctors) {
            list.add(toDoctorResponseDTO(doctor));
        }
        return list;
    }

    public List<DepartmentResponseDTO> getDepartmentsByFloor(Integer floor) {
        return toResponseDTOList(departmentRepository.findDepartmentsByFloorNative(floor));
    }
}