package com.edusys.modules.students.service.impl;

import com.edusys.modules.students.dto.request.StudentRequest;
import com.edusys.modules.students.dto.response.StudentResponse;
import com.edusys.modules.students.entity.Student;
import com.edusys.modules.students.entity.StudentClass;
import com.edusys.modules.students.entity.StudentStatus;
import com.edusys.modules.students.mapper.StudentMapper;
import com.edusys.modules.students.repository.StudentClassRepository;
import com.edusys.modules.students.repository.StudentRepository;
import com.edusys.modules.students.repository.StudentStatusRepository;
import com.edusys.modules.students.service.StudentService;
import com.edusys.modules.users.entity.Role;
import com.edusys.modules.users.repository.RoleRepository;
import com.edusys.modules.users.repository.UserRepository;
import com.edusys.core.utils.StringUtils;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentClassRepository studentClassRepository;
    private final StudentStatusRepository studentStatusRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final StudentMapper studentMapper;
    private final PasswordEncoder passwordEncoder;
    private final com.edusys.core.utils.ExcelUtils excelUtils;

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getAll() {
        return studentRepository.findAll().stream()
                .map(studentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentResponse> getByClassId(UUID classId) {
        return studentRepository.findByStudentClassId(classId).stream()
                .map(studentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getById(UUID id) {
        return studentRepository.findById(id)
                .map(studentMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponse getByCode(String code) {
        return studentRepository.findByCode(code)
                .map(studentMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with code: " + code));
    }

    @Override
    @Transactional
    public StudentResponse create(StudentRequest request) {
        if (studentRepository.existsByCode(request.getCode())) {
            throw new RuntimeException("Student code already exists: " + request.getCode());
        }

        Student student = studentMapper.toEntity(request);
        
        // Auto-create User if not provided
        if (request.getUserId() == null) {
            String username = StringUtils.normalize(request.getFullName()) + "_" + request.getCode().toLowerCase();
            String email = username + "@gmail.com";
            
            // Check if user already exists
            if (userRepository.existsByUsername(username)) {
                // Add a random suffix if username exists
                username += "_" + UUID.randomUUID().toString().substring(0, 4);
                email = username + "@gmail.com";
            }

            // Default password is DOB in ddMMyyyy format
            String rawPassword = "password123"; // Fallback
            if (request.getDateOfBirth() != null) {
                rawPassword = request.getDateOfBirth().format(DateTimeFormatter.ofPattern("ddMMyyyy"));
            }

            com.edusys.modules.users.entity.User newUser = com.edusys.modules.users.entity.User.builder()
                    .username(username)
                    .password(passwordEncoder.encode(rawPassword))
                    .fullName(request.getFullName())
                    .email(email)
                    .build();

            // Assign STUDENT role
            Role studentRole = roleRepository.findByCode("STUDENT")
                    .orElseThrow(() -> new RuntimeException("Default STUDENT role not found"));
            newUser.setRoles(new HashSet<>(Collections.singletonList(studentRole)));

            newUser = userRepository.save(newUser);
            student.setUser(newUser);
        } else {
            com.edusys.modules.users.entity.User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new EntityNotFoundException("User not found: " + request.getUserId()));
            student.setUser(user);
        }

        // Link to Class if provided
        if (request.getStudentClassId() != null) {
            StudentClass studentClass = studentClassRepository.findById(request.getStudentClassId())
                    .orElseThrow(() -> new EntityNotFoundException("Student Class not found: " + request.getStudentClassId()));
            student.setStudentClass(studentClass);
        }

        student = studentRepository.save(student);

        // Record initial status
        updateStatus(student.getId(), request.getStatus() != null ? request.getStatus() : "ACTIVE", "Initial status (Auto-account created)");

        return studentMapper.toResponse(student);
    }

    @Override
    @Transactional
    public StudentResponse update(UUID id, StudentRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));

        String oldStatus = student.getStatus();
        studentMapper.updateEntity(request, student);

        // Update relations if changed
        if (request.getStudentClassId() != null) {
            StudentClass studentClass = studentClassRepository.findById(request.getStudentClassId())
                    .orElseThrow(() -> new EntityNotFoundException("Student Class not found"));
            student.setStudentClass(studentClass);
        }

        student = studentRepository.save(student);

        // Record status change if it happened
        if (request.getStatus() != null && !request.getStatus().equals(oldStatus)) {
            updateStatus(id, request.getStatus(), "Status updated via record update");
        }

        return studentMapper.toResponse(student);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Student not found with id: " + id));
        studentRepository.delete(student);
    }

    @Override
    @Transactional
    public void updateStatus(UUID studentId, String statusCode, String reason) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));

        student.setStatus(statusCode);
        studentRepository.save(student);

        StudentStatus statusHistory = StudentStatus.builder()
                .student(student)
                .statusCode(statusCode)
                .statusName(statusCode) // Map to display name if available
                .startDate(LocalDate.now())
                .reason(reason)
                .build();
        
        studentStatusRepository.save(statusHistory);
    }

    @Override
    public byte[] exportToExcel(UUID classId) {
        List<StudentResponse> students = classId != null ? getByClassId(classId) : getAll();
        try {
            return excelUtils.exportStudents(students);
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to export students to Excel", e);
        }
    }

    @Override
    @Transactional
    public com.edusys.modules.students.dto.response.ImportResponse importFromExcel(UUID classId, org.springframework.web.multipart.MultipartFile file) {
        try {
            List<StudentRequest> requests = excelUtils.importStudents(file.getInputStream());
            int total = requests.size();
            int success = 0;
            int failed = 0;
            List<String> errors = new ArrayList<>();

            for (StudentRequest request : requests) {
                try {
                    // Set class ID if provided
                    if (classId != null) {
                        request.setStudentClassId(classId);
                    }
                    create(request);
                    success++;
                } catch (Exception e) {
                    failed++;
                    errors.add("Error importing student " + request.getCode() + ": " + e.getMessage());
                }
            }

            return com.edusys.modules.students.dto.response.ImportResponse.builder()
                    .total(total)
                    .success(success)
                    .failed(failed)
                    .errors(errors)
                    .build();
        } catch (java.io.IOException e) {
            throw new RuntimeException("Failed to read Excel file", e);
        }
    }
}
