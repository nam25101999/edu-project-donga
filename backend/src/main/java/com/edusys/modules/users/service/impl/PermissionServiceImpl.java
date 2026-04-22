package com.edusys.modules.users.service.impl;

import com.edusys.modules.users.dto.response.PermissionResponse;
import com.edusys.modules.users.entity.Permission;
import com.edusys.modules.users.repository.PermissionRepository;
import com.edusys.modules.users.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;

    @Override
    public List<PermissionResponse> getAllPermissions() {
        return permissionRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public Map<String, List<PermissionResponse>> getPermissionsByModule() {
        return getAllPermissions().stream()
                .collect(Collectors.groupingBy(PermissionResponse::getModule));
    }

    private PermissionResponse mapToResponse(Permission permission) {
        return PermissionResponse.builder()
                .id(permission.getId())
                .code(permission.getCode())
                .name(permission.getName())
                .module(permission.getModule())
                .description(permission.getDescription())
                .build();
    }
}
