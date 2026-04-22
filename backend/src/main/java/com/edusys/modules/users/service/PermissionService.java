package com.edusys.modules.users.service;

import com.edusys.modules.users.dto.response.PermissionResponse;
import java.util.List;
import java.util.Map;

public interface PermissionService {
    List<PermissionResponse> getAllPermissions();
    Map<String, List<PermissionResponse>> getPermissionsByModule();
}
