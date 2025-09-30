package com.example.patientDoctorManagement.UserDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class OtpDto {
	@Email(message = "Enter a valid email")
    @NotBlank(message = "Email required")
    private String email;

    @NotBlank(message = "OTP required")
    private String otp;

    @NotBlank(message = "Password required")
    private String password;

    @NotBlank(message = "Confirm Password required")
    private String confirmPassword;
}
