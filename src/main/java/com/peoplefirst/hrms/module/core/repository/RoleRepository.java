package com.peoplefirst.hrms.module.core.repository;

import com.peoplefirst.hrms.module.core.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    // Spring magically writes a "SELECT * FROM roles WHERE role_name = ?" query for this!
    Optional<Role> findByRoleName(String roleName);
}