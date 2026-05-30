package com.Santhoshkumar.vaccinebackend.modules.identity.service;

import com.Santhoshkumar.vaccinebackend.modules.identity.dto.request.UserCreationRequest;
import com.Santhoshkumar.vaccinebackend.common.dto.response.PageResponse;
import com.Santhoshkumar.vaccinebackend.modules.identity.dto.response.StaffSummaryResponse;
import com.Santhoshkumar.vaccinebackend.modules.identity.dto.response.UserResponse;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UserService {

    UserResponse createNewUser(UserCreationRequest request);

    // Thêm tham số page và size
    PageResponse<UserResponse> getAllUsers(int page, int size, String search, String maQuyen);

    UserResponse updateUser(UUID id, UserCreationRequest request);

    void toggleLock(UUID id);

    List<StaffSummaryResponse> getStaffsByRole(String roleName);

}
