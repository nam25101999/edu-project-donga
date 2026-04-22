package com.edusys.security.service;

import com.edusys.modules.staff.entity.Employee;
import com.edusys.modules.staff.repository.EmployeeRepository;
import com.edusys.modules.students.entity.Student;
import com.edusys.modules.students.repository.StudentRepository;
import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserIdentifierResolver {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final EmployeeRepository employeeRepository;

    /**
     * Resolves a User from a generic identifier (Email, Student Code, or Employee Code).
     */
    public Optional<User> resolveUser(String identifier) {
        // 1. Try search by Email
        Optional<User> userByEmail = userRepository.findByEmail(identifier);
        if (userByEmail.isPresent()) return userByEmail;

        // 2. Try search by Student Code
        Optional<Student> student = studentRepository.findByCode(identifier);
        if (student.isPresent()) return Optional.ofNullable(student.get().getUser());

        // 3. Try search by Employee Code
        Optional<Employee> employee = employeeRepository.findByEmployeeCode(identifier);
        if (employee.isPresent()) return Optional.ofNullable(employee.get().getUser());

        // 4. Fallback search by Username
        return userRepository.findByUsername(identifier);
    }
}
