package com.personalfinance.services.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString(exclude = {"password"})
public class UserRegistrationRequestDTO {
	@NotBlank(message = "{user.fullname.required}")
	@Size(max = 100, message = "{user.fullname.size}")
	private String fullName;
	
	@NotBlank(message = "{user.email.required}")
	@Size(max = 150, message = "{user.email.size}")
	@Email(message = "{user.email.invalid}")
	private String email;
	
	@NotBlank(message = "{user.password.required}")
	@Size(min = 8, max = 72, message = "{user.password.size}")
	@Pattern(
			regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^\\w\\s])[A-Za-z\\d!@#$%&*$.?]+$",
			message = "{user.password.pattern}"
	)
	private String password;
}
