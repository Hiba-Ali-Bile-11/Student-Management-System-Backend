package edu.project.StudentManagment.Repository;

import edu.project.StudentManagment.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {


    // Search Student
    @Query("""
            SELECT s FROM Student s
            WHERE 
            LOWER(s.firstName) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(s.lastName) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(s.gender) = LOWER(:keyword)
            OR LOWER(s.address) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(s.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(s.department.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            """)
    Collection<Student> searchStudent(
            @Param("keyword") String keyword
    );


    // Get All Students ordered by ID
    List<Student> findAllByOrderByIdAsc();

}