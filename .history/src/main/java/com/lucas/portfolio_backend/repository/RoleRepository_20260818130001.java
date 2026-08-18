package com.lucas.portfolio_backend.repository;

import com.lucas.portfolio_backend.entity.Role;
import com.lucas.portfolio_backend.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;


public interface RoleRepository extends JpaRepository<Role, Long>{
    Optional<Role> findByName(List<Role> findByName(RoleName name););    
}
