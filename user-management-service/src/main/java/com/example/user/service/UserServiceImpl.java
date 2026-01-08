package com.example.user.service;

import java.util.List;

import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.user.custom.UserNotFoundException;
import com.example.user.dto.UserDTO;
import com.example.user.entity.User;
import com.example.user.repository.UserRepository;


import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {
	
	private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);
	
	private ModelMapper modelMapper;
	
	private UserRepository userRepository;

	@Override
	public UserDTO createUser(UserDTO userDto) {
		
		logger.info("Creating a new user with data: {}", userDto);
		
		
		User user = modelMapper.map(userDto, User.class);
		logger.info("Mapped UserDTO to User entity: {}", user);
		
		
		User savedUser = userRepository.save(user);
		logger.info("User successfully saved in the database with ID: {}", savedUser.getId());
		
		logger.info("Mapped User entity to UserDto");
		return modelMapper.map(savedUser, UserDTO.class);
	}

	@Override
	public UserDTO getUserById(Long id) {
		
		logger.info("finding user by id : {},",id);
		User user = userRepository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("User not Found.!"));
		
		logger.info("user found : {}",user.getId());
		
		return modelMapper.map(user, UserDTO.class);
	}

	@Override
	public List<UserDTO> getAllUser() {
		
		logger.info("Fetch all users : {} ");
		
		List<User> users = userRepository.findAll();
		logger.info("All users : {}",users);
		
		return users.stream()
				.map(user -> modelMapper.map(user, UserDTO.class))
				.collect(Collectors.toList());
	}

	@Override
	public UserDTO updateUser(UserDTO userDto, Long userId) {
		
		logger.info("update user : {}");
		
		User existingUser = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found"));
		logger.info("Fetched user by id {} ", existingUser);
		
		logger.info("Update user : {}");
		existingUser.setFirstName(userDto.getFirstName());
		existingUser.setLastName(userDto.getLastName());
		existingUser.setEmail(userDto.getEmail());
		
		
		User savedUser = userRepository.save(existingUser);
		logger.info("Saved user in the DB", savedUser);
		
		return modelMapper.map(savedUser, UserDTO.class);
	}

	@Override
	public void deleteUser(Long id) {
		
		logger.info("Delete user : {}");
		
		Optional<User> optionalUser = userRepository.findById(id);
		logger.info("Fetched user by id : {}", optionalUser.get());
		
		if(optionalUser.isPresent()) {
			User user = optionalUser.get();
			
			userRepository.delete(user);
			logger.info("Deleted User : {}", user);
			
		}else {
			throw new UserNotFoundException("User not found.!");
		}
		
		
		
	}
	
	

}
