package com.example.Tiliproject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tiliproject.Entity.Role;
import com.example.Tiliproject.Services.IRoleService;

@CrossOrigin(origins = "http://localhost:4200")

@RestController
public class RoleController {

	@Autowired
	IRoleService roleServ;
	@PostMapping("/addRole")
	public Role addRole(@RequestBody Role r)
	{
		return roleServ.addRole(r);
	}
	
}
