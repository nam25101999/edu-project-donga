package com.edusys.modules.staff.service.impl;

import com.edusys.modules.staff.dto.request.EmployeeRequest;
import com.edusys.modules.staff.dto.response.EmployeeResponse;
import com.edusys.modules.staff.entity.Department;
import com.edusys.modules.staff.entity.Employee;
import com.edusys.modules.staff.entity.Position;
import com.edusys.modules.staff.entity.EmployeePosition;
import com.edusys.modules.staff.mapper.EmployeeMapper;
import com.edusys.modules.staff.repository.DepartmentRepository;
import com.edusys.modules.staff.repository.EmployeeRepository;
import com.edusys.modules.staff.repository.PositionRepository;
import com.edusys.modules.staff.repository.EmployeePositionRepository;
import com.edusys.modules.staff.service.EmployeeService;
import com.edusys.modules.users.entity.Role;
import com.edusys.modules.users.entity.User;
import com.edusys.modules.users.repository.RoleRepository;
import com.edusys.modules.users.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeServiceImpl.class);

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final PositionRepository positionRepository;
    private final EmployeePositionRepository employeePositionRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeResponse> getAll() {
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeResponse> getByDepartmentId(UUID departmentId) {
        return employeeRepository.findByDepartmentId(departmentId).stream()
                .map(employeeMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeResponse getById(UUID id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));
    }

    @Override
    public EmployeeResponse getByEmployeeCode(String employeeCode) {
        return employeeRepository.findByEmployeeCode(employeeCode)
                .map(employeeMapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with code: " + employeeCode));
    }

    @Override
    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        if (employeeRepository.existsByEmployeeCode(request.getEmployeeCode())) {
            throw new RuntimeException("Employee code already exists: " + request.getEmployeeCode());
        }

        Employee employee = employeeMapper.toEntity(request);

        // Auto-create User account if no userId is provided
        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new EntityNotFoundException("User not found: " + request.getUserId()));
            employee.setUser(user);
        } else {
            // Create a new User with username = employeeCode, password = employeeCode
            String username = request.getEmployeeCode();
            if (userRepository.existsByUsername(username)) {
                log.warn("Username '{}' already exists, linking to existing user", username);
                User existingUser = userRepository.findByUsername(username)
                        .orElseThrow(() -> new RuntimeException("User not found: " + username));
                employee.setUser(existingUser);
            } else {
                Set<Role> roles = new HashSet<>();
                roleRepository.findByCode("STAFF").ifPresent(roles::add);

                User newUser = User.builder()
                        .username(username)
                        .password(passwordEncoder.encode(username))
                        .fullName(request.getFullName())
                        .email(request.getEmail())
                        .phone(request.getPhone())
                        .roles(roles)
                        .build();
                newUser = userRepository.save(newUser);
                employee.setUser(newUser);
                log.info("Auto-created user account '{}' for employee '{}'", username, request.getFullName());
            }
        }

        // Link to Department if provided
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new EntityNotFoundException("Department not found: " + request.getDepartmentId()));
            employee.setDepartment(department);
        }

        // Link to Positions if provided
        if (request.getPositionIds() != null && !request.getPositionIds().isEmpty()) {
            List<Position> positions = positionRepository.findAllById(request.getPositionIds());
            
            for (Position pos : positions) {
                if (Boolean.TRUE.equals(pos.getIsUnique())) {
                    // Check if anyone else is holding this position
                    boolean alreadyHeld = employeePositionRepository.existsByPositionIdAndEndDateIsNull(pos.getId());
                    if (alreadyHeld) {
                        throw new RuntimeException("Chức vụ '" + pos.getName() + "' hiện đã có người đảm nhiệm. Mỗi đơn vị chỉ có 1 vị trí này.");
                    }
                }
            }

            Set<EmployeePosition> employeePositions = positions.stream()
                    .<EmployeePosition>map(pos -> EmployeePosition.builder()
                            .employee(employee)
                            .position(pos)
                            .startDate(LocalDateTime.now())
                            .build())
                    .collect(Collectors.toSet());
            employee.setEmployeePositions(employeePositions);
        }

        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    @Transactional
    public EmployeeResponse update(UUID id, EmployeeRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));

        employeeMapper.updateEntity(request, employee);

        // Update relations
        if (request.getDepartmentId() != null) {
            Department department = departmentRepository.findById(request.getDepartmentId())
                    .orElseThrow(() -> new EntityNotFoundException("Department not found"));
            employee.setDepartment(department);
        }

        if (request.getPositionIds() != null) {
            List<Position> positions = positionRepository.findAllById(request.getPositionIds());
            
            for (Position pos : positions) {
                if (Boolean.TRUE.equals(pos.getIsUnique())) {
                    // Check if anyone ELSE is holding this position
                    boolean alreadyHeldByOther = employeePositionRepository.existsByPositionIdAndEmployeeIdNotAndEndDateIsNull(pos.getId(), id);
                    if (alreadyHeldByOther) {
                        throw new RuntimeException("Chức vụ '" + pos.getName() + "' hiện đã có người đảm nhiệm. Mỗi đơn vị chỉ có 1 vị trí này.");
                    }
                }
            }
            
            // Simple sync logic: replace all for now, or keep existing ones
            // For a production app, we would match IDs and update/remove/add
            Set<EmployeePosition> employeePositions = positions.stream()
                    .<EmployeePosition>map(pos -> EmployeePosition.builder()
                            .employee(employee)
                            .position(pos)
                            .startDate(LocalDateTime.now())
                            .build())
                    .collect(Collectors.toSet());
            
            employee.getEmployeePositions().clear();
            employee.getEmployeePositions().addAll(employeePositions);
        }

        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Employee not found with id: " + id));
        employeeRepository.delete(employee);
    }
}
