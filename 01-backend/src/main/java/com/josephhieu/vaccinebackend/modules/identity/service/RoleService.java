package com.Santhoshkumar.vaccinebackend.modules.identity.service;

import com.Santhoshkumar.vaccinebackend.modules.identity.dto.response.RoleResponse;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleService {

    List<RoleResponse> getAllRoles();
}
