package com.example.patientDoctorManagement.UserDto;

import jakarta.validation.constraints.Pattern;
import lombok.Data;
@Data
public class PasswordDto {
	@Pattern(regexp = "^.*(?=.{8,250})(?=..*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$", message = "* Confirm Password must contain one uppercase, lowercase, number and special charecter and 8 charecters atleast")
	private String password;
	@Pattern(regexp = "^.*(?=.{8,250})(?=..*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$", message = "* Confirm Password must contain one uppercase, lowercase, number and special charecter and 8 charecters atleast")
	private String confirmPassword;
}
