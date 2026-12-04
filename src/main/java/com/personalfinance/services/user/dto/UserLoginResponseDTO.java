package com.personalfinance.services.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserLoginResponseDTO {
	private String accessToken;
	private String tokenType;
	private long expiresIn;
	private UserInfoDTO user;
}
