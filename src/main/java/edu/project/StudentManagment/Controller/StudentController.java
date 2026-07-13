package edu.project.StudentManagment.Controller;

import edu.project.StudentManagment.DTO.Student.CreateStudentRequestDto;
import edu.project.StudentManagment.DTO.Student.StudentResponseDto;
import edu.project.StudentManagment.DTO.Student.UpdateStudentRequestDto;
import edu.project.StudentManagment.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;



import java.util.Collection;

@RestController
@RequestMapping("/student")
public class StudentController {


    private final StudentService studentService;


    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    // get all students
    @GetMapping("/all")
    public Collection<StudentResponseDto> getAllStudents() {

        return studentService.getAllStudents();
    }


    // get student by id
    @GetMapping("{id}")
    public StudentResponseDto getStudent(@PathVariable Long id) {

        return studentService.getStudent(id);
    }


    // create student
    @PostMapping
    public void createStudent(
            @Valid @RequestBody CreateStudentRequestDto student) {

        studentService.addStudent(student);
    }


    // update student
    @PutMapping("{id}")
    public void updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStudentRequestDto student) {

        studentService.updateStudent(id, student);
    }


    // delete student
    @DeleteMapping("{id}")
    public void deleteStudent(@PathVariable Long id) {

        studentService.removeStudent(id);
    }


    // search student

    @GetMapping("/search/{keyword}")
    public Collection<StudentResponseDto> searchStudent(
            @PathVariable String keyword
    ) {

        return studentService.searchStudent(keyword);
    }
}