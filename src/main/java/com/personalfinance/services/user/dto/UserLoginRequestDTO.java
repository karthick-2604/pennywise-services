package com.personalfinance.services.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginRequestDTO {
	@NotBlank(message = "{user.email.required}")
	@Email(message = "{user.email.invalid}")
	private String email;
	
	@NotBlank(message = "{user.password.required}")
	private String password;
}
