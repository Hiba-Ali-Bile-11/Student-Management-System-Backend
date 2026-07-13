package edu.project.StudentManagment.Model;
//import edu.project.StudentManagment.Model.Department;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String firstName;

    @Column(nullable = false, length = 100)
    private String lastName;

    @Column(length = 20)
    private String gender;

    @Column(nullable = false)
    private Integer age;

    @Column(length = 250)
    private String address;

    @Column(nullable = false, length = 20)
    private String phone;

    @Column(length = 20)
    private String parentPhone;


    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;


}
