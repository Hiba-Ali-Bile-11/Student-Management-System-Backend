package edu.project.StudentManagment.Service;

import edu.project.StudentManagment.DTO.Student.CreateStudentRequestDto;
import edu.project.StudentManagment.DTO.Student.StudentResponseDto;
import edu.project.StudentManagment.DTO.Student.UpdateStudentRequestDto;
import edu.project.StudentManagment.Model.Department;
import edu.project.StudentManagment.Model.Student;
import edu.project.StudentManagment.Repository.DepartmentRepository;
import edu.project.StudentManagment.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class StudentService {

    private final StudentRepository repo;
    private final DepartmentRepository departmentRepo;


    public StudentService(StudentRepository repo, DepartmentRepository departmentRepo) {
        this.repo = repo;
        this.departmentRepo = departmentRepo;
    }


    // Add Student
    public void addStudent(CreateStudentRequestDto studentRequest) {

        Department department = departmentRepo
                .findById(studentRequest.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));


        Student newStudent = new Student(
                null,
                studentRequest.getFirstName(),
                studentRequest.getLastName(),
                studentRequest.getGender(),
                studentRequest.getAge(),
                studentRequest.getAddress(),
                studentRequest.getPhone(),
                studentRequest.getParentPhone(),
                department
        );


        repo.save(newStudent);
    }



    // Get Student By Id
    public StudentResponseDto getStudent(Long studentId) {

        Student result = repo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return StudentResponseDto.from(result);
    }



    // Get All Students
    public Collection<StudentResponseDto> getAllStudents() {

        Collection<Student> result = repo.findAllByOrderByIdAsc();

        return StudentResponseDto.from(result);
    }



    // Delete Student
    public void removeStudent(Long studentId) {

        Student student = repo.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        repo.delete(student);
    }



    // Update Student
    public void updateStudent(Long id, UpdateStudentRequestDto studentRequest) {


        Student student = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));


        Department department = departmentRepo
                .findById(studentRequest.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));


        Student updatedStudent = new Student(
                student.getId(),
                studentRequest.getFirstName(),
                studentRequest.getLastName(),
                studentRequest.getGender(),
                studentRequest.getAge(),
                studentRequest.getAddress(),
                studentRequest.getPhone(),
                studentRequest.getParentPhone(),
                department
        );


        repo.save(updatedStudent);
    }



    // Search Student
    public Collection<StudentResponseDto> searchStudent(String keyword) {

        Collection<Student> students = repo.searchStudent(keyword);

        return StudentResponseDto.from(students);
    }

}