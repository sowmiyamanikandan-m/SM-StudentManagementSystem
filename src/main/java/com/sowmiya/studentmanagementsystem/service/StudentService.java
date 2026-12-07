
package com.sowmiya.studentmanagementsystem.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sowmiya.studentmanagementsystem.entity.Student;
import com.sowmiya.studentmanagementsystem.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;

    public StudentService(StudentRepository studentRepository,
                          PasswordEncoder passwordEncoder) {
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Student addStudent(Student student) {

        if (studentRepository.existsByStudentRegNo(student.getStudentRegNo())) {
            throw new RuntimeException("Registration Number already exists!");
        }

        if (student.getPassword() == null || student.getPassword().isBlank()) {
            throw new RuntimeException("Student password is required!");
        }

        student.setPassword(passwordEncoder.encode(student.getPassword()));

        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Student not found with ID: " + id));
    }

    public Student updateStudent(Integer id, Student student) {

        Student existingStudent = getStudentById(id);

        if (!existingStudent.getStudentRegNo().equals(student.getStudentRegNo())
                && studentRepository.existsByStudentRegNo(student.getStudentRegNo())) {
            throw new RuntimeException("Registration Number already exists!");
        }

        existingStudent.setStudentRegNo(student.getStudentRegNo());
        existingStudent.setStudentName(student.getStudentName());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setDepartment(student.getDepartment());
        existingStudent.setCgpa(student.getCgpa());

        if (student.getPassword() != null && !student.getPassword().isBlank()) {
            existingStudent.setPassword(
                    passwordEncoder.encode(student.getPassword()));
        }

        return studentRepository.save(existingStudent);
    }

    public void deleteStudent(Integer id) {

        Student existingStudent = getStudentById(id);

        studentRepository.delete(existingStudent);
    }
}
