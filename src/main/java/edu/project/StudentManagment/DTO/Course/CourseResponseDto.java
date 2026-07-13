package edu.project.StudentManagment.DTO.Course;

import edu.project.StudentManagment.Model.Course;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class CourseResponseDto {

    private Long id;
    private String courseName;
    private Integer creditHours;
    private Integer departmentId;
    private String department;

    public static CourseResponseDto from(Course course) {

        return new CourseResponseDto(
                course.getId(),
                course.getCourseName(),
                course.getCreditHours(),
                course.getDepartment().getId(),
                course.getDepartment().getName()
        );
    }

    public static Collection<CourseResponseDto> from(Collection<Course> courses) {

        List<CourseResponseDto> responses = new ArrayList<>();

        for (Course course : courses) {

            responses.add(from(course));
        }

        return responses;
    }
}
