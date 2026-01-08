package com.example.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

	
	

	@NotEmpty(message = "User first name should not be null")
	private String firstName;
	
	@NotEmpty(message = "User lastname should not be null")
	private String lastName;
	
	@NotEmpty(message = "User email should not null or empty")
	@Email(message = "Email address should be valid")
	private String email;
	
}
