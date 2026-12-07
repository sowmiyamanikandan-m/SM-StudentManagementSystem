
package com.sowmiya.studentmanagementsystem.repository;

import com.sowmiya.studentmanagementsystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    boolean existsByStudentRegNo(String studentRegNo);

    Optional<Student> findByStudentRegNo(String studentRegNo);

}
