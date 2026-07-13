package edu.project.StudentManagment.Controller;

import edu.project.StudentManagment.DTO.Department.CreateDepartmentRequestDto;
import edu.project.StudentManagment.DTO.Department.DepartmentResponseDto;
import edu.project.StudentManagment.DTO.Department.UpdateDepartmentRequestDto;
import edu.project.StudentManagment.Service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;


@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService departmentService;


    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }


    // get all departments
    @GetMapping("/all")
    public Collection<DepartmentResponseDto> getAllDepartments() {

        return departmentService.getAllDepartments();
    }


    // get department by id
    @GetMapping("{id}")
    public DepartmentResponseDto getDepartment(@PathVariable Integer id) {

        return departmentService.getDepartment(id);
    }


    // create department
    @PostMapping
    public void createDepartment(
            @Valid @RequestBody CreateDepartmentRequestDto department) {

        departmentService.addDepartment(department);
    }


    // delete department
    @DeleteMapping("{id}")
    public void deleteDepartment(@PathVariable Integer id) {

        departmentService.removeDepartment(id);
    }

    // update department
    @PutMapping("{id}")
    public void updateDepartment(
            @PathVariable Integer id,
            @Valid @RequestBody UpdateDepartmentRequestDto department) {

        departmentService.updateDepartment(id, department);
    }
}