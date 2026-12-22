package com.developia.hospital.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.developia.hospital.dto.DoctorRequestDTO;
import com.developia.hospital.dto.DoctorResponseDTO;
import com.developia.hospital.model.Department;
import com.developia.hospital.model.Doctor;
import com.developia.hospital.repository.DepartmentRepository;
import com.developia.hospital.repository.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    private DoctorResponseDTO toResponseDTO(Doctor doctor) {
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

    private List<DoctorResponseDTO> toResponseDTOList(List<Doctor> doctors) {
        List<DoctorResponseDTO> list = new ArrayList<>();
        for (Doctor doctor : doctors) {
            list.add(toResponseDTO(doctor));
        }
        return list;
    }

    public List<DoctorResponseDTO> getAllDoctors() {
        return toResponseDTOList(doctorRepository.findAll());
    }

    public DoctorResponseDTO getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Həkim tapılmadı id: " + id));
        return toResponseDTO(doctor);
    }

    public DoctorResponseDTO createDoctor(DoctorRequestDTO requestDTO) {
        Department department = departmentRepository.findById(requestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı id: " + requestDTO.getDepartmentId()));

        Doctor doctor = new Doctor();
        doctor.setFullName(requestDTO.getFullName());
        doctor.setSpecialty(requestDTO.getSpecialty());
        doctor.setEmail(requestDTO.getEmail());
        doctor.setExperienceYears(requestDTO.getExperienceYears());
        doctor.setDepartment(department);

        Doctor saved = doctorRepository.save(doctor);
        return toResponseDTO(saved);
    }

    public DoctorResponseDTO updateDoctor(Long id, DoctorRequestDTO requestDTO) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Həkim tapılmadı id: " + id));

        Department department = departmentRepository.findById(requestDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Şöbə tapılmadı id: " + requestDTO.getDepartmentId()));

        doctor.setFullName(requestDTO.getFullName());
        doctor.setSpecialty(requestDTO.getSpecialty());
        doctor.setEmail(requestDTO.getEmail());
        doctor.setExperienceYears(requestDTO.getExperienceYears());
        doctor.setDepartment(department);

        Doctor updated = doctorRepository.save(doctor);
        return toResponseDTO(updated);
    }

    public void deleteDoctor(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Həkim tapılmadı id: " + id));
        doctorRepository.delete(doctor);
    }

    public List<DoctorResponseDTO> searchByName(String fullName) {
        return toResponseDTOList(doctorRepository.findByFullNameContainingIgnoreCase(fullName));
    }

    public List<DoctorResponseDTO> getDoctorsBySpecialty(String specialty) {
        return toResponseDTOList(doctorRepository.findBySpecialty(specialty));
    }

    public List<DoctorResponseDTO> getDoctorsByExperienceGreaterThan(Integer experienceYears) {
        return toResponseDTOList(doctorRepository.findByExperienceYearsGreaterThan(experienceYears));
    }

    public List<DoctorResponseDTO> getTop5MostExperiencedDoctors() {
        return toResponseDTOList(doctorRepository.findTop5MostExperiencedDoctorsNative());
    }

    public long countAllDoctors() {
        return doctorRepository.countAllDoctorsNative();
    }
}