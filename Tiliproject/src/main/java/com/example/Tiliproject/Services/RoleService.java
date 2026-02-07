package com.example.Tiliproject.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Tiliproject.Entity.Role;
import com.example.Tiliproject.Repository.RoleRepository;


@Service
public class RoleService implements IRoleService {

	
	@Autowired
	RoleRepository roleRep;
	@Override
	public Role addRole(Role r) {
		// TODO Auto-generated method stub
		return roleRep.save(r);
	}

}