package com.example.patientDoctorManagement.EntityCreation;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Data
public class Userregister {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(min = 3, max = 20, message = "* Name should be 3~20 charecters")
    private String name;
    @Email(message = "* Email should be Proper")
    @NotBlank(message = "* Email is Required")
    private String email;
    @Pattern(regexp = "^.*(?=.{8,250})(?=..*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$", message = "* Password must contain one uppercase, lowercase, number and special charecter and 8 charecters atleast")
    private String password;
    @Pattern(regexp = "^.*(?=.{8,250})(?=..*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=]).*$", message = "* Confirm Password must contain one uppercase, lowercase, number and special charecter and 8 charecters atleast")
    private String confirmPassword;
    @DecimalMin(value = "6000000000", message = "* Mobile Number should be Proper")
    @DecimalMax(value = "9999999999", message = "* Mobile Number should be Proper")
    @jakarta.validation.constraints.NotNull(message = "* Mobile Number is Required")
    private Long mobile;
    @jakarta.validation.constraints.NotNull(message = "* Gender is Required")
    private String gender;

    private String symptoms;

    private LocalDate appointmentDate;

    private Integer billDue;

    private String medicineDetails;
}
