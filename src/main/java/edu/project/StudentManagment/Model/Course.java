package edu.project.StudentManagment.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String courseName;

    @Column(nullable = false)
    private Integer creditHours;

    @ManyToOne
    @JoinColumn(name = "DepartmentId", nullable = false)
    private Department department;
}