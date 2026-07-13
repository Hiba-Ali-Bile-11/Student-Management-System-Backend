package edu.project.StudentManagment.Model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Departments")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;
}