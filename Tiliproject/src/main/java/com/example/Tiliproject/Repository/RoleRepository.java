package com.example.Tiliproject.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Tiliproject.Entity.Role;
import com.example.Tiliproject.Entity.numrole;


@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
	Optional<Role> findByName(numrole name);
}