package com.edusys.modules.users.service.impl;

import com.edusys.modules.staff.repository.EmployeeRepository;
import com.edusys.modules.students.repository.StudentRepository;
import com.edusys.modules.users.dto.request.PasswordChangeRequest;
import com.edusys.modules.users.dto.request.UpdateProfileRequest;
import com.edusys.modules.users.dto.request.UserRequest;
import com.edusys.modules.users.dto.response.UserResponse;
import com.edusys.modules.users.entity.Role;
import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.mapper.UserMapper;
import com.edusys.modules.users.repository.RoleRepository;
import com.edusys.modules.users.repository.UserRepository;
import com.edusys.modules.users.service.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final StudentRepository studentRepository;
    private final EmployeeRepository employeeRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(String search, String roleCode, Boolean active, Pageable pageable) {
        Specification<User> spec = Specification.where(null);

        if (active != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("isActive"), active));
        }

        if (StringUtils.hasText(roleCode)) {
            spec = spec.and((root, query, cb) -> {
                Join<User, Role> roles = root.join("roles", JoinType.INNER);
                return cb.equal(roles.get("code"), roleCode);
            });
        }

        if (StringUtils.hasText(search)) {
            spec = spec.and((root, query, cb) -> {
                String likeSearch = "%" + search.toLowerCase() + "%";
                return cb.or(
                        cb.like(cb.lower(root.get("fullName")), likeSearch),
                        cb.like(cb.lower(root.get("username")), likeSearch),
                        cb.like(cb.lower(root.get("email")), likeSearch));
            });
        }

        return userRepository.findAll(spec, pageable)
                .map(this::mapToResponseWithProfile);
    }

    private UserResponse mapToResponseWithProfile(User user) {
        UserResponse response = userMapper.toResponse(user);

        // Find if student
        studentRepository.findByUserId(user.getId()).ifPresent(student -> {
            java.util.Map<String, Object> details = new java.util.HashMap<>();
            details.put("type", "STUDENT");
            details.put("code", student.getCode());
            details.put("fullName", student.getFullName());
            if (student.getDepartment() != null)
                details.put("departmentName", student.getDepartment().getName());
            if (student.getMajor() != null)
                details.put("majorName", student.getMajor().getName());
            if (student.getStudentClass() != null)
                details.put("className", student.getStudentClass().getName());
            if (student.getCohort() != null)
                details.put("cohort", student.getCohort());
            response.setProfileDetails(details);
        });

        // Find if employee (if not already found as student)
        if (response.getProfileDetails() == null) {
            employeeRepository.findByUserId(user.getId()).ifPresent(employee -> {
                java.util.Map<String, Object> details = new java.util.HashMap<>();
                details.put("type", "STAFF");
                details.put("code", employee.getEmployeeCode());
                details.put("fullName", employee.getFullName());
                if (employee.getDepartment() != null)
                    details.put("departmentName", employee.getDepartment().getName());
                if (employee.getEmployeePositions() != null) {
                    details.put("positions", employee.getEmployeePositions().stream()
                            .map(ep -> ep.getPosition().getName())
                            .collect(java.util.stream.Collectors.toList()));
                }
                response.setProfileDetails(details);
            });
        }

        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        return mapToResponseWithProfile(user);
    }

    @Override
    @Transactional
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists: " + request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists: " + request.getEmail());
        }

        if (request.getPassword() == null || request.getPassword().isBlank()) {
            throw new RuntimeException("Password is required for new users");
        }
        if (request.getPassword().length() < 6) {
            throw new RuntimeException("Password must be at least 6 characters");
        }

        User user = userMapper.toEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        if (request.getRoleIds() != null && !request.getRoleIds().isEmpty()) {
            Set<Role> roles = new HashSet<>(roleRepository.findAllById(request.getRoleIds()));
            user.setRoles(roles);
        }

        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    @Transactional
    public UserResponse updateUser(UUID id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));

        userMapper.updateEntity(request, user);

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        if (request.getRoleIds() != null) {
            Set<Role> roles = new HashSet<>(roleRepository.findAllById(request.getRoleIds()));
            user.setRoles(roles);
        }

        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    @Transactional
    public void deleteUser(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        userRepository.delete(user);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(this::mapToResponseWithProfile)
                .orElseThrow(() -> new EntityNotFoundException("User not found with username: " + username));
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return getByUsername(username);
    }

    @Override
    @Transactional
    public UserResponse updateProfile(UpdateProfileRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found with username: " + username));

        if (request.getFullName() != null)
            user.setFullName(request.getFullName());
        if (request.getEmail() != null)
            user.setEmail(request.getEmail());
        if (request.getPhone() != null)
            user.setPhone(request.getPhone());
        if (request.getAvatarUrl() != null)
            user.setAvatarUrl(request.getAvatarUrl());

        return userMapper.toResponse(userRepository.save(user));
    }

    @Override
    @Transactional
    public void changePassword(PasswordChangeRequest request) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new EntityNotFoundException("User not found with username: " + username));

        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new RuntimeException("Incorrect current password");
        }

        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("Passwords do not match");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }
}
