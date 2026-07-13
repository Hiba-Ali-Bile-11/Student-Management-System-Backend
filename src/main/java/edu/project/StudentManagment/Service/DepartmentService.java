package edu.project.StudentManagment.Service;

import edu.project.StudentManagment.DTO.Department.CreateDepartmentRequestDto;
import edu.project.StudentManagment.DTO.Department.DepartmentResponseDto;
import edu.project.StudentManagment.DTO.Department.UpdateDepartmentRequestDto;
import edu.project.StudentManagment.Model.Department;
import edu.project.StudentManagment.Repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class DepartmentService {

    private final DepartmentRepository repo;


    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }


    // Add Department
    public void addDepartment(CreateDepartmentRequestDto departmentRequest) {

        Department newDepartment = new Department(
                null,
                departmentRequest.getName()
        );

        repo.save(newDepartment);
    }


    // Get By Id
    public DepartmentResponseDto getDepartment(Integer departmentId) {

        Department result = repo.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        return DepartmentResponseDto.from(result);
    }


    // Delete
    public void removeDepartment(Integer departmentId) {

        Department department = repo.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        repo.delete(department);
    }


    // Get All

    public Collection<DepartmentResponseDto> getAllDepartments() {

        Collection<Department> result = repo.findAllByOrderByIdAsc();

        return DepartmentResponseDto.from(result);
    }


    // Update
    public void updateDepartment(Integer id, UpdateDepartmentRequestDto departmentRequest) {

        Department dep = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));


        Department newDepartment = new Department(
                dep.getId(),
                departmentRequest.getName()
        );

        repo.save(newDepartment);
    }

}