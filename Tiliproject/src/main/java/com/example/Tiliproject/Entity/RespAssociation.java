package com.example.Tiliproject.Entity;

import java.util.Set;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RespAssociation extends User{

	public RespAssociation() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RespAssociation(Long id, @NotBlank @Size(max = 20) String username,
			@NotBlank @Size(max = 50) @Email String email, @NotBlank @Size(max = 120) String password, Set<Role> roles,
			String resetToken) {
		super(id, username, email, password, roles, resetToken);
		// TODO Auto-generated constructor stub
	}

	public RespAssociation(Long id, @NotBlank @Size(max = 20) String username,
			@NotBlank @Size(max = 50) @Email String email, @NotBlank @Size(max = 120) String password,
			Set<Role> roles) {
		super(id, username, email, password, roles);
		// TODO Auto-generated constructor stub
	}

	public RespAssociation(Long id) {
		super(id);
		// TODO Auto-generated constructor stub
	}

	public RespAssociation(String username, String email, String password) {
		super(username, email, password);
		// TODO Auto-generated constructor stub
	}

}
