package com.example.Tiliproject.Services;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import com.example.Tiliproject.Entity.User;


public interface Iuserservice {
    Optional<User> getUserById(Long userId);
    public boolean isPasswordAlreadyInUse(String password) ;
	public List<User> getalluser() ;
	//public User addUserFile(Long id, MultipartFile file) throws IOException;

}
