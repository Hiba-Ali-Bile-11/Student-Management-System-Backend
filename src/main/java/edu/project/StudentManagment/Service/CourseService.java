package edu.project.StudentManagment.Service;

import edu.project.StudentManagment.DTO.Course.CreateCourseRequestDto;
import edu.project.StudentManagment.DTO.Course.CourseResponseDto;
import edu.project.StudentManagment.DTO.Course.UpdateCourseRequestDto;
import edu.project.StudentManagment.Model.Course;
import edu.project.StudentManagment.Model.Department;
import edu.project.StudentManagment.Repository.CourseRepository;
import edu.project.StudentManagment.Repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class CourseService {

    private final CourseRepository repo;
    private final DepartmentRepository departmentRepo;

    public CourseService(CourseRepository repo, DepartmentRepository departmentRepo) {
        this.repo = repo;
        this.departmentRepo = departmentRepo;
    }


    // Add Course
    public void addCourse(CreateCourseRequestDto courseRequest) {

        Department department = departmentRepo.findById(courseRequest.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Course newCourse = new Course(
                null,
                courseRequest.getCourseName(),
                courseRequest.getCreditHours(),
                department
        );

        repo.save(newCourse);
    }


    // Get By id
    public CourseResponseDto getCourse(Long courseId) {

        Course result = repo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return CourseResponseDto.from(result);
    }


    // Delete
    public void removeCourse(Long courseId) {

        Course course = repo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        repo.delete(course);
    }


    // Get All
    public Collection<CourseResponseDto> getAllCourses() {

        Collection<Course> result = repo.findAllByOrderByIdAsc();

        return CourseResponseDto.from(result);
    }


    // Update
    public void updateCourse(Long id, UpdateCourseRequestDto courseRequest) {

        Course course = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Department department = departmentRepo.findById(courseRequest.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));


        Course newCourse = new Course(
                course.getId(),
                courseRequest.getCourseName(),
                courseRequest.getCreditHours(),
                department
        );

        repo.save(newCourse);
    }
}