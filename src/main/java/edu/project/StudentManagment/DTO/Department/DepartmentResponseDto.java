package edu.project.StudentManagment.DTO.Department;

import edu.project.StudentManagment.Model.Department;
import lombok.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class DepartmentResponseDto {

    private Integer id;
    private String name;


    public static DepartmentResponseDto from(Department department) {

        return new DepartmentResponseDto(
                department.getId(),
                department.getName()
        );
    }


    public static Collection<DepartmentResponseDto> from(Collection<Department> departments) {

        List<DepartmentResponseDto> responses = new ArrayList<>();

        for (Department dep : departments) {

            responses.add(from(dep));
        }

        return responses;
    }
}
