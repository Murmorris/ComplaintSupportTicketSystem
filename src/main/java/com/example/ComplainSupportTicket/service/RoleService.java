package com.example.ComplainSupportTicket.service;

import com.example.ComplainSupportTicket.model.Role;
import java.util.List;
import java.util.Optional;

public interface RoleService {
    Role createRole(Role role);

    List<Role> getAllRoles();

    Optional<Role> getRoleById(Long id);

    void deleteRole(Long id);
}
