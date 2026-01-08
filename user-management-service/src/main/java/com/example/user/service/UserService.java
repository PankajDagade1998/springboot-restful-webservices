package com.example.user.service;

import java.util.List;

import com.example.user.dto.UserDTO;



public interface UserService {
	
	UserDTO createUser(UserDTO userDto);
	
	UserDTO getUserById(Long id);
	
	List<UserDTO> getAllUser();
	
	UserDTO updateUser(UserDTO userDto, Long userId);
	
	void deleteUser(Long id);

}
