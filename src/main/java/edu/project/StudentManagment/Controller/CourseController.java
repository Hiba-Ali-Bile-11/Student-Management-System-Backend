package edu.project.StudentManagment.Controller;

import edu.project.StudentManagment.DTO.Course.CreateCourseRequestDto;
import edu.project.StudentManagment.DTO.Course.CourseResponseDto;
import edu.project.StudentManagment.DTO.Course.UpdateCourseRequestDto;
import edu.project.StudentManagment.Service.CourseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;


@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) {
        this.service = service;
    }


    // Add Course
    @PostMapping
    public void addCourse(@Valid @RequestBody CreateCourseRequestDto courseRequest) {

        service.addCourse(courseRequest);
    }


    @GetMapping("/all")
    public Collection<CourseResponseDto> getAllCourses() {
        return service.getAllCourses();
    }


    @GetMapping("/{id}")
    public CourseResponseDto getCourse(@PathVariable Long id) {
        return service.getCourse(id);
    }


    // Delete Course
    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {

        service.removeCourse(id);
    }


    // Update Course
    @PutMapping("/{id}")
    public void updateCourse(
            @PathVariable Long id,
            @Valid @RequestBody UpdateCourseRequestDto courseRequest) {

        service.updateCourse(id, courseRequest);
    }
}