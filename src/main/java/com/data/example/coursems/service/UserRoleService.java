package com.data.example.coursems.service;

import com.data.example.coursems.entity.UserRole;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserRoleService {
    Page<UserRole> getUserRoles(Pageable pageable, String roleName);
}