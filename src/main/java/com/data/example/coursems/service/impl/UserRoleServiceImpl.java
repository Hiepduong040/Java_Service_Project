package com.data.example.coursems.service.impl;

import com.data.example.coursems.entity.UserRole;
import com.data.example.coursems.repository.UserRoleRepository;
import com.data.example.coursems.service.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserRoleServiceImpl implements UserRoleService {

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Override
    public Page<UserRole> getUserRoles(Pageable pageable, String roleName) {
        if (roleName != null && !roleName.isEmpty()) {
            return userRoleRepository.findByRoleRoleNameContainingIgnoreCase(roleName, pageable);
        }
        return userRoleRepository.findAll(pageable);
    }
}