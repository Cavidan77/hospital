package com.developia.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.developia.hospital.model.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

	@Query(value = "SELECT * FROM departments WHERE floor = ?1", nativeQuery = true)
	List<Department> findDepartmentsByFloorNative(Integer floor);
}
