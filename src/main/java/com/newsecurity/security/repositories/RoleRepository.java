package com.newsecurity.security.repositories;

import com.newsecurity.security.models.AppRole;
import com.newsecurity.security.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {

    Optional<Role> findByRoleName(AppRole appRole);
}
