
package com.sowmiya.studentmanagementsystem;

import com.sowmiya.studentmanagementsystem.entity.Admin;
import com.sowmiya.studentmanagementsystem.entity.Student;
import com.sowmiya.studentmanagementsystem.repository.AdminRepository;
import com.sowmiya.studentmanagementsystem.repository.StudentRepository;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AdminRepository adminRepository;
    private final StudentRepository studentRepository;

    public CustomUserDetailsService(
            AdminRepository adminRepository,
            StudentRepository studentRepository) {

        this.adminRepository = adminRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // Check Admin account first
        Admin admin = adminRepository.findByUsername(username)
                .orElse(null);

        if (admin != null) {
            return User.builder()
                    .username(admin.getUsername())
                    .password(admin.getPassword())
                    .roles("ADMIN")
                    .build();
        }

        // Check Student account
        Student student = studentRepository.findByStudentRegNo(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found"));

        return User.builder()
                .username(student.getStudentRegNo())
                .password(student.getPassword())
                .roles("STUDENT")
                .build();
    }
}
