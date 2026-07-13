package edu.project.StudentManagment.DTO.Student;

import edu.project.StudentManagment.Model.Student;
import lombok.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class StudentResponseDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String gender;
    private Integer age;
    private String address;
    private String phone;
    private String parentPhone;
    private String department;


    public static StudentResponseDto from(Student student) {

        return new StudentResponseDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getGender(),
                student.getAge(),
                student.getAddress(),
                student.getPhone(),
                student.getParentPhone(),
                student.getDepartment().getName()
        );
    }


    public static Collection<StudentResponseDto> from(Collection<Student> students) {

        List<StudentResponseDto> responses = new ArrayList<>();

        for (Student student : students) {

            responses.add(from(student));
        }

        return responses;
    }
}